package dev.langchain4j.internal;

import static dev.langchain4j.internal.Utils.merge;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class UtilsMergeTest {

    @Test
    void merge_rejects_duplicate_key_when_earlier_value_is_null() {
        Map<String, Integer> first = new HashMap<>();
        first.put("k", null);

        assertThatThrownBy(() -> merge(first, Map.of("k", 2)))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessage("Duplicate key: k");
    }

    @Test
    void merge_rejects_duplicate_key_when_values_are_non_null() {
        assertThatThrownBy(() -> merge(Map.of("k", 1), Map.of("k", 2)))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessage("Duplicate key: k");
    }

    @Test
    void merge_succeeds_for_distinct_keys_including_null_value() {
        Map<String, Integer> first = new HashMap<>();
        first.put("one", null);

        assertThat(merge(first, Map.of("two", 2))).containsEntry("one", null).containsEntry("two", 2);
    }
}
