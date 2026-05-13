package com.mona.models;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;


public class HotelChainMapper implements RowMapper<HotelChain> {

    @Override
    public HotelChain mapRow(ResultSet rs, int rowNum) throws SQLException {
        HotelChain hotelChain = new HotelChain();
        hotelChain.setChainId(rs.getLong("chain_id"));
        hotelChain.setName(rs.getString("name"));
        hotelChain.setCentralOfficeAddress(rs.getString("central_office_address"));
        hotelChain.setContactEmail(rs.getString("contact_email"));
        hotelChain.setContactPhone(rs.getString("contact_phone"));
        return hotelChain;
    }
}

