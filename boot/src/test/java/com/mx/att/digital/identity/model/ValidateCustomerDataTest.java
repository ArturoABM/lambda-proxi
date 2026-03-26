package com.mx.att.digital.identity.model;

import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ValidateCustomerDataTest {

    @Test
    void validateCustomerData_records_workCorrectly() {
        // Creamos AssociatedLine
        ValidateCustomerResponse.AssociatedLine line1 = new ValidateCustomerResponse.AssociatedLine(
                "line1", "5551234567", "folio123", "brandA", "typeX"
        );
        ValidateCustomerResponse.AssociatedLine line2 = new ValidateCustomerResponse.AssociatedLine(
                "line2", "5559876543", "folio456", "brandB", "typeY"
        );

        // Creamos CustomerInfo
        ValidateCustomerResponse.CustomerInfo customerInfo =
                new ValidateCustomerResponse.CustomerInfo(List.of(line1, line2));

        // Creamos Data
        ValidateCustomerResponse data = new ValidateCustomerResponse(
                "uuid123", "00", "Success", 0L, customerInfo
        );

        // Creamos ValidateCustomerData principal
        OffsetDateTime now = OffsetDateTime.now();
        ApiResponse<ValidateCustomerResponse> validateData = new ApiResponse<>(
                "OK", "Customer validated", data, now
        );

        // Validamos valores
        assertThat(validateData.status()).isEqualTo("OK");
        assertThat(validateData.message()).isEqualTo("Customer validated");
        assertThat(validateData.data()).isSameAs(data);
        assertThat(validateData.timestamp()).isSameAs(now);

        // Validamos nested objects
        assertThat(validateData.data().uuid()).isEqualTo("uuid123");
        assertThat(validateData.data().resultCode()).isEqualTo("00");
        assertThat(validateData.data().resultDesc()).isEqualTo("Success");
        assertThat(validateData.data().customerInfo().associatedLines()).containsExactly(line1, line2);

        assertThat(line1.lineId()).isEqualTo("line1");
        assertThat(line1.phoneNumber()).isEqualTo("5551234567");
        assertThat(line1.folio()).isEqualTo("folio123");
        assertThat(line1.brandId()).isEqualTo("brandA");
        assertThat(line1.typeId()).isEqualTo("typeX");
    }

    @Test
    void validateCustomerData_apiResponse_wrapper_works() {
        // Creamos datos
        ValidateCustomerResponse.AssociatedLine line = new ValidateCustomerResponse.AssociatedLine(
                "line1", "5551234567", "folio123", "brandA", "typeX"
        );
        ValidateCustomerResponse.CustomerInfo customerInfo =
                new ValidateCustomerResponse.CustomerInfo(List.of(line));
        ValidateCustomerResponse data = new ValidateCustomerResponse(
                "uuid123", "00", "Success", 0L, customerInfo
        );
        OffsetDateTime now = OffsetDateTime.now();

        // Envolvemos en ApiResponse
        ApiResponse<ValidateCustomerResponse> apiResponse = new ApiResponse<>(
                "OK", "Success", data, OffsetDateTime.now()
        );

        // Validamos el wrapper
        assertThat(apiResponse.status()).isEqualTo("OK");
        assertThat(apiResponse.message()).isEqualTo("Success");
        assertThat(apiResponse.data()).isSameAs(data);
        assertThat(apiResponse.timestamp()).isNotNull();
    }
}
