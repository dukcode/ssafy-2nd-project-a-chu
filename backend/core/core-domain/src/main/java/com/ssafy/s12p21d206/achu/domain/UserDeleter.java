package com.ssafy.s12p21d206.achu.domain;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class UserDeleter {

  private final BabyRepository babyRepository;
  private final MemoryRepository memoryRepository;
  private final GoodsRepository goodsRepository;

  public UserDeleter(
      BabyRepository babyRepository,
      MemoryRepository memoryRepository,
      GoodsRepository goodsRepository) {
    this.babyRepository = babyRepository;
    this.memoryRepository = memoryRepository;
    this.goodsRepository = goodsRepository;
  }

  @Transactional
  public void deleteAllOfUser(User user) {
    memoryRepository.deleteByUser(user);
    babyRepository.deleteByUser(user);
    goodsRepository.deleteByUser(user);
  }
}
