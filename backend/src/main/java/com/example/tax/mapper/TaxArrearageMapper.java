package com.example.tax.mapper;

import com.example.tax.config.TaxArrearageColumnProperties;
import com.example.tax.dto.ItemStatistic;
import com.example.tax.dto.StatusStatistic;
import com.example.tax.dto.TaxpayerDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface TaxArrearageMapper {

    @Select("SELECT SUM(" + TaxArrearageColumnProperties.AMOUNT_COLUMN + ") FROM tax_arrearage")
    BigDecimal sumArrearageAmount();

    @Select("<script>SELECT COUNT(DISTINCT ${nameColumn}) FROM tax_arrearage</script>")
    Long countDistinctTaxpayers(@Param("nameColumn") String nameColumn);

    @Select("SELECT COUNT(*) FROM tax_arrearage WHERE " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " &gt;= #{amount}")
    Long countTaxpayersOverAmount(@Param("amount") BigDecimal amount);

    @Select({
            "<script>",
            "SELECT ${statusColumn} AS status,",
            "       SUM(" + TaxArrearageColumnProperties.AMOUNT_COLUMN + ") AS totalAmount,",
            "       COUNT(DISTINCT ${nameColumn}) AS taxpayerCount",
            "  FROM tax_arrearage",
            " GROUP BY ${statusColumn}",
            " ORDER BY totalAmount DESC",
            "</script>"
    })
    @Results({
            @Result(column = "status", property = "status"),
            @Result(column = "totalAmount", property = "totalAmount"),
            @Result(column = "taxpayerCount", property = "taxpayerCount")
    })
    List<StatusStatistic> groupByStatus(@Param("statusColumn") String statusColumn,
                                        @Param("nameColumn") String nameColumn);

    @Select({
            "<script>",
            "SELECT ${itemColumn} AS item,",
            "       SUM(" + TaxArrearageColumnProperties.AMOUNT_COLUMN + ") AS totalAmount,",
            "       COUNT(DISTINCT ${nameColumn}) AS taxpayerCount",
            "  FROM tax_arrearage",
            " GROUP BY ${itemColumn}",
            " ORDER BY totalAmount DESC",
            "</script>"
    })
    @Results({
            @Result(column = "item", property = "item"),
            @Result(column = "totalAmount", property = "totalAmount"),
            @Result(column = "taxpayerCount", property = "taxpayerCount")
    })
    List<ItemStatistic> groupByItem(@Param("itemColumn") String itemColumn,
                                    @Param("nameColumn") String nameColumn);

    @Select({
            "<script>",
            "SELECT ${nameColumn} AS taxpayerName,",
            "       ${statusColumn} AS taxpayerStatus,",
            "       ${itemColumn} AS taxItem,",
            "       " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " AS taxAmount",
            "  FROM tax_arrearage",
            " WHERE " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " &gt;= #{amount}",
            " ORDER BY " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " DESC",
            "</script>"
    })
    @Results({
            @Result(column = "taxpayerName", property = "taxpayerName"),
            @Result(column = "taxpayerStatus", property = "taxpayerStatus"),
            @Result(column = "taxItem", property = "taxItem"),
            @Result(column = "taxAmount", property = "taxAmount")
    })
    List<TaxpayerDetail> findTaxpayersOverAmount(@Param("amount") BigDecimal amount,
                                                 @Param("nameColumn") String nameColumn,
                                                 @Param("statusColumn") String statusColumn,
                                                 @Param("itemColumn") String itemColumn);

    @Select({
            "<script>",
            "SELECT ${nameColumn} AS taxpayerName,",
            "       ${statusColumn} AS taxpayerStatus,",
            "       ${itemColumn} AS taxItem,",
            "       " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " AS taxAmount",
            "  FROM tax_arrearage",
            " WHERE ${statusColumn} = #{statusValue}",
            " ORDER BY " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " DESC",
            "</script>"
    })
    @Results({
            @Result(column = "taxpayerName", property = "taxpayerName"),
            @Result(column = "taxpayerStatus", property = "taxpayerStatus"),
            @Result(column = "taxItem", property = "taxItem"),
            @Result(column = "taxAmount", property = "taxAmount")
    })
    List<TaxpayerDetail> findTaxpayersByStatus(@Param("statusValue") String statusValue,
                                               @Param("statusColumn") String statusColumn,
                                               @Param("nameColumn") String nameColumn,
                                               @Param("itemColumn") String itemColumn);

    @Select({
            "<script>",
            "SELECT ${nameColumn} AS taxpayerName,",
            "       ${statusColumn} AS taxpayerStatus,",
            "       ${itemColumn} AS taxItem,",
            "       " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " AS taxAmount",
            "  FROM tax_arrearage",
            " WHERE ${itemColumn} = #{itemValue}",
            " ORDER BY " + TaxArrearageColumnProperties.AMOUNT_COLUMN + " DESC",
            "</script>"
    })
    @Results({
            @Result(column = "taxpayerName", property = "taxpayerName"),
            @Result(column = "taxpayerStatus", property = "taxpayerStatus"),
            @Result(column = "taxItem", property = "taxItem"),
            @Result(column = "taxAmount", property = "taxAmount")
    })
    List<TaxpayerDetail> findTaxpayersByItem(@Param("itemValue") String itemValue,
                                             @Param("itemColumn") String itemColumn,
                                             @Param("nameColumn") String nameColumn,
                                             @Param("statusColumn") String statusColumn);
}
