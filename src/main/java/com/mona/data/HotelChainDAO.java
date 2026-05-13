package com.mona.data;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.mona.models.HotelChain;
import com.mona.models.HotelChainMapper;

@Repository
public class HotelChainDAO implements HotelChainDAOInterface {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addHotelChain(HotelChain hotelChain) {
        String sql = "INSERT INTO hotel_chains (name, central_office_address, contact_email, contact_phone) VALUES (?, ?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, hotelChain.getName(), hotelChain.getCentralOfficeAddress(), hotelChain.getContactEmail(), hotelChain.getContactPhone());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateHotelChain(int id,HotelChain hotelChain) {
        String sql = "UPDATE hotel_chains SET name=?, central_office_address=?, contact_email=?, contact_phone=? WHERE chain_id=?";
        int rowsAffected = jdbcTemplate.update(sql, hotelChain.getName(), hotelChain.getCentralOfficeAddress(), hotelChain.getContactEmail(), hotelChain.getContactPhone(), id);
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteHotelChain(int chainId) {
        String sql = "DELETE FROM hotel_chains WHERE chain_id=?";
        int rowsAffected = jdbcTemplate.update(sql, chainId);
        return rowsAffected > 0;
    }

    @Override
    public HotelChain getHotelChainById(int chainId) {
        String sql = "SELECT * FROM hotel_chains WHERE chain_id=?";
        return jdbcTemplate.queryForObject(sql, new HotelChainMapper(), chainId);
    }

    @Override
    public List<HotelChain> getAllHotelChains() {
        String sql = "SELECT * FROM hotel_chains";
        return jdbcTemplate.query(sql, new HotelChainMapper());
    }

    @Override
    public List<HotelChain> searchHotelChains(String searchTerm) {
        String sql = "SELECT * FROM hotel_chains WHERE name LIKE ?";
        return jdbcTemplate.query(sql, new HotelChainMapper(), "%" + searchTerm + "%");
    }
}
