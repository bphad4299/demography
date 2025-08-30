package com.demography.service;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.demography.dto.RandomUserResponse;
import com.demography.dto.UserResult;
import com.demography.entity.DemographicData;
import com.demography.repository.DemographicDataRepository;

@Service
public class DataInitializationService {

	private static final Logger log = LoggerFactory.getLogger(DataInitializationService.class);
	private final RestTemplate restTemplate;
	private final DemographicDataRepository repository;

	private static final String API_URL = "https://randomuser.me/api/?results=500&inc=nat,dob,registered";

	@Autowired
	public DataInitializationService(RestTemplate restTemplate, DemographicDataRepository repository) {
		this.restTemplate = restTemplate;
		this.repository = repository;
	}

	public void initializeData() {
		log.info("Fetching data from external API...");
		RandomUserResponse response = restTemplate.getForObject(API_URL, RandomUserResponse.class);

		if (response != null && response.getResults() != null) {
			log.info("Successfully fetched {} records from the API.", response.getResults().size());

			List<String> allowedCountries = Arrays.asList("US", "CA");
			int minAge = 25;
			int maxAge = 45;
			LocalDate startDate = LocalDate.now().minusYears(10);
			LocalDate endDate = LocalDate.now();

			List<DemographicData> filteredData = response.getResults().stream().filter(Objects::nonNull)
					.filter(user -> user.getNat() != null && allowedCountries.contains(user.getNat()))
					.filter(user -> user.getDob() != null && user.getDob().getAge() >= minAge
							&& user.getDob().getAge() <= maxAge)
					.filter(user -> {
						if (user.getRegistered() == null || user.getRegistered().getDate() == null)
							return false;
						LocalDate registeredDate = ZonedDateTime.parse(user.getRegistered().getDate()).toLocalDate();
						return !registeredDate.isBefore(startDate) && !registeredDate.isAfter(endDate);
					}).map(this::mapToDemographicData).collect(Collectors.toList());

			repository.saveAll(filteredData);
			log.info("Saved {} filtered records to the database.", filteredData.size());
		} else {
			log.error("Failed to fetch data from the API.");
		}
	}

	private DemographicData mapToDemographicData(UserResult user) {
		String country = user.getNat();
		int age = user.getDob().getAge();
		LocalDate registeredDate = ZonedDateTime.parse(user.getRegistered().getDate()).toLocalDate();
		return new DemographicData(country, age, registeredDate);
	}
}
