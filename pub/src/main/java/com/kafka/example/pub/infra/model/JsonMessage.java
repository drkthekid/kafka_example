package com.kafka.example.pub.infra.model;

import com.fasterxml.jackson.annotation.JsonKey;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class JsonMessage {

        @JsonProperty("id")
        private String id;

        @JsonProperty("name")
        private String name;

}
