package com.scaleitup.systemdesign.service;

import com.scaleitup.systemdesign.domain.Topic;
import com.scaleitup.systemdesign.dto.TopicResponse;
import com.scaleitup.systemdesign.repository.TopicRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    private static final Logger log = LoggerFactory.getLogger(TopicService.class);

    private final TopicRepository topicRepository;

    public TopicService(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    @Cacheable(value = "topics", key = "'all'")
    public List<TopicResponse> getTopics() {
        log.info("Fetching system design topics");
        
        return topicRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private TopicResponse toResponse(Topic topic) {
        return new TopicResponse(
                topic.getId(),
                topic.getTitle(),
                topic.getDescription(),
                topic.getCategory(),
                topic.getContent(),
                topic.getCreatedAt()
        );
    }
}
