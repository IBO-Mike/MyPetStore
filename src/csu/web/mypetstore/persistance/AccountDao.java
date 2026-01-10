package csu.web.mypetstore.persistance;

import csu.web.mypetstore.domain.Account;

import java.sql.ResultSet;

public interface AccountDao {
    Account getAccountByUsername(String username);

    Account getAccountByUsernameAndPassword(Account account);

    void insertAccount(Account account);

    boolean isUsernameExist(String username);

    void insertProfile(Account account);

    void insertSignon(Account account);

    void updateAccount(Account account);

    void updateProfile(Account account);

    void updateSignon(Account account);

}