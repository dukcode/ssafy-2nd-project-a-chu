package com.ssafy.s12p21d206.achu.domain;

import org.springframework.stereotype.Service;

@Service
public class UserService {

  private final UserFinder userFinder;
  private final UserDeleter userDeleter;

  public UserService(UserFinder userFinder, UserDeleter userDeleter) {
    this.userFinder = userFinder;
    this.userDeleter = userDeleter;
  }

  public UserDetail findSellerInfo(User user) {
    return userFinder.findUserDetail(user);
  }

  public void delete(User user) {
    userDeleter.deleteBabyByUser(user);
    userDeleter.deleteMemoryByUser(user);
    userDeleter.deleteGoodsByUser(user);
  }
}
