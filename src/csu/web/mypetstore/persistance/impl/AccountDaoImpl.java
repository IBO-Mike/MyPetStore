package csu.web.mypetstore.persistance.impl;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.persistance.AccountDao;
import csu.web.mypetstore.persistance.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDaoImpl implements AccountDao {

    private static final String GET_ACCOUNT_BY_USERNAME =
            "SELECT account.userid, account.email, account.firstname, account.lastname, account.status, " +
                    "account.addr1 AS address1, account.addr2 AS address2, account.city, account.state, " +
                    "account.zip, account.country, account.phone, " +
                    "profile.langpref AS languagePreference, profile.favcategory AS favouriteCategoryId, " +
                    "profile.mylistopt AS listOption, profile.banneropt AS bannerOption, bannerdata.bannername " +
                    "FROM account, profile, bannerdata " +
                    "WHERE account.userid = ? " +
                    "AND profile.userid = account.userid " +
                    "AND LOWER(profile.favcategory) = LOWER(bannerdata.favcategory)";

    private static final String GET_ACCOUNT_BY_USERNAME_AND_PASSWORD =
            "SELECT signon.username AS userid, account.email, account.firstname, account.lastname, account.status, " +
                    "account.addr1 AS address1, account.addr2 AS address2, account.city, account.state, " +
                    "account.zip, account.country, account.phone, " +
                    "profile.langpref AS languagePreference, profile.favcategory AS favouriteCategoryId, " +
                    "profile.mylistopt AS listOption, profile.banneropt AS bannerOption, bannerdata.bannername " +
                    "FROM account, profile, signon, bannerdata " +
                    "WHERE signon.username = ? AND signon.password = ? " +
                    "AND account.userid = signon.username " +
                    "AND profile.userid = account.userid " +
                    "AND LOWER(profile.favcategory) = LOWER(bannerdata.favcategory)";

    private static final String INSERT_ACCOUNT =
            "INSERT INTO account (userid, email, firstname, lastname, status, addr1, addr2, city, state, zip, country, phone) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String INSERT_PROFILE =
            "INSERT INTO profile (userid, langpref, favcategory, mylistopt, banneropt) VALUES (?, ?, ?, ?, ?)";

    private static final String INSERT_SIGNON =
            "INSERT INTO signon (username, password) VALUES (?, ?)";

    private static final String UPDATE_ACCOUNT =
            "UPDATE account SET email=?, firstname=?, lastname=?, status=?, addr1=?, addr2=?, city=?, state=?, zip=?, country=?, phone=? WHERE userid=?";

    private static final String UPDATE_PROFILE =
            "UPDATE profile SET langpref=?, favcategory=?, mylistopt=?, banneropt=? WHERE userid=?";

    private static final String UPDATE_SIGNON =
            "UPDATE signon SET password=? WHERE username=?";

    private static final String CHECK_USERNAME_EXIST =
            "SELECT COUNT(*) FROM signon WHERE username = ?";

    @Override
    public boolean isUsernameExist(String username) {
        boolean exists = false;
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(CHECK_USERNAME_EXIST);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = rs.getInt(1) > 0;
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }

    @Override
    public Account getAccountByUsername(String username) {
        Account account = null;
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(GET_ACCOUNT_BY_USERNAME);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                account = resultSetToAccount(rs);
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return account;
    }

    @Override
    public Account getAccountByUsernameAndPassword(Account account) {
        Account result = null;
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(GET_ACCOUNT_BY_USERNAME_AND_PASSWORD);
            ps.setString(1, account.getUsername());
            ps.setString(2, account.getPassword());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                result = resultSetToAccount(rs);
            }
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public void insertAccount(Account account) {
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(INSERT_ACCOUNT);
            ps.setString(1, account.getUsername());
            ps.setString(2, account.getEmail());
            ps.setString(3, account.getFirstName());
            ps.setString(4, account.getLastName());
            ps.setString(5, account.getStatus() == null ? "OK" : account.getStatus());
            ps.setString(6, account.getAddress1());
            ps.setString(7, account.getAddress2());
            ps.setString(8, account.getCity());
            ps.setString(9, account.getState());
            ps.setString(10, account.getZip());
            ps.setString(11, account.getCountry());
            ps.setString(12, account.getPhone());
            ps.executeUpdate();
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void insertProfile(Account account) {
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(INSERT_PROFILE);
            ps.setString(1, account.getUsername());
            ps.setString(2, account.getLanguagePreference());
            ps.setString(3, account.getFavouriteCategoryId());
            ps.setInt(4, account.isListOption() ? 1 : 0);
            ps.setInt(5, account.isBannerOption() ? 1 : 0);
            ps.executeUpdate();
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void insertSignon(Account account) {
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(INSERT_SIGNON);
            ps.setString(1, account.getUsername());
            ps.setString(2, account.getPassword());
            ps.executeUpdate();
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateAccount(Account account) {
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(UPDATE_ACCOUNT);
            ps.setString(1, account.getEmail());
            ps.setString(2, account.getFirstName());
            ps.setString(3, account.getLastName());
            ps.setString(4, account.getStatus());
            ps.setString(5, account.getAddress1());
            ps.setString(6, account.getAddress2());
            ps.setString(7, account.getCity());
            ps.setString(8, account.getState());
            ps.setString(9, account.getZip());
            ps.setString(10, account.getCountry());
            ps.setString(11, account.getPhone());
            ps.setString(12, account.getUsername());
            ps.executeUpdate();
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateProfile(Account account) {
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(UPDATE_PROFILE);
            ps.setString(1, account.getLanguagePreference());
            ps.setString(2, account.getFavouriteCategoryId());
            ps.setInt(3, account.isListOption() ? 1 : 0);
            ps.setInt(4, account.isBannerOption() ? 1 : 0);
            ps.setString(5, account.getUsername());
            ps.executeUpdate();
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateSignon(Account account) {
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(UPDATE_SIGNON);
            ps.setString(1, account.getPassword());
            ps.setString(2, account.getUsername());
            ps.executeUpdate();
            DBUtil.closePreparedStatement(ps);
            DBUtil.closeConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Account resultSetToAccount(ResultSet rs) throws Exception {
        Account account = new Account();
        account.setUsername(rs.getString("userid"));
        account.setEmail(rs.getString("email"));
        account.setFirstName(rs.getString("firstname"));
        account.setLastName(rs.getString("lastname"));
        account.setStatus(rs.getString("status"));
        account.setAddress1(rs.getString("address1"));
        account.setAddress2(rs.getString("address2"));
        account.setCity(rs.getString("city"));
        account.setState(rs.getString("state"));
        account.setZip(rs.getString("zip"));
        account.setCountry(rs.getString("country"));
        account.setPhone(rs.getString("phone"));
        account.setLanguagePreference(rs.getString("languagePreference"));
        account.setFavouriteCategoryId(rs.getString("favouriteCategoryId"));
        account.setListOption(rs.getInt("listOption") == 1);
        account.setBannerOption(rs.getInt("bannerOption") == 1);
        String rawBanner = rs.getString("bannername");
        if (rawBanner != null && rawBanner.contains("src")) {
            int start = rawBanner.indexOf("src");
            int firstQuote = rawBanner.indexOf("'", start);
            int secondQuote = rawBanner.indexOf("'", firstQuote + 1);
            if (firstQuote != -1 && secondQuote != -1) {
                rawBanner = rawBanner.substring(firstQuote + 1, secondQuote);
                int lastSlash = rawBanner.lastIndexOf("/");
                if (lastSlash != -1) {
                    rawBanner = rawBanner.substring(lastSlash + 1);
                }
            }
        }
        account.setBannerName(rawBanner);
        return account;
    }
}
