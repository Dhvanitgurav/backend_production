package com.bitesharing.service;

import com.bitesharing.dto.FoodFreshnessResult;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

/** Backward-compatible alias for {@code freshness.mode=GEMINI}. */
@Service
@ConditionalOnProperty(value = "freshness.mode", havingValue = "PYTHON")
@RequiredArgsConstructor
public class LegacyFoodService implements FoodFreshnessService {

    private final MlVisionFreshnessClient mlVisionFreshnessClient;

    @Override
    public FoodFreshnessResult analyze(byte[] imageBytes, String filename) {
        return mlVisionFreshnessClient.analyze(imageBytes, filename);
    }
}
