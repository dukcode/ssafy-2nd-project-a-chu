package com.ssafy.s12p21d206.achu.domain;

import org.springframework.stereotype.Component;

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

  public void deleteBabyByUser(User user) {
    babyRepository.deleteByUser(user);
  }

  public void deleteMemoryByUser(User user) {
    memoryRepository.deleteByUser(user);
  }

  public void deleteGoodsByUser(User user) {
    goodsRepository.deleteByUser(user);
  }
}
