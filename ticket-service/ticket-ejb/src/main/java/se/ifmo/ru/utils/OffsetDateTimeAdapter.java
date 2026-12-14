package se.ifmo.ru.utils;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import java.time.OffsetDateTime;

public class OffsetDateTimeAdapter extends XmlAdapter<String, OffsetDateTime> {
    @Override
    public OffsetDateTime unmarshal(String value){
        return value == null ? null : OffsetDateTime.parse(value);
    }
    @Override
    public String marshal(OffsetDateTime value){
        return value == null ? null : value.toString();
    }
}
