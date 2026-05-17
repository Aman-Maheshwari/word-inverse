package com.points72.wordinverter.service;

import com.points72.wordinverter.dto.InvertRequest;
import com.points72.wordinverter.dto.RequestResponseDto;

import java.util.List;

public interface WordInverterService {

    RequestResponseDto invert(InvertRequest request);

    List<RequestResponseDto> getHistory();

    List<RequestResponseDto> searchByWord(String word);
}
