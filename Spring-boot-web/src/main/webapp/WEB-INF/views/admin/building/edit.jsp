<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="/common/taglib.jsp" %>
<html>
<head>
    <title>Thông tin tòa nhà</title>
</head>
<body>
<div class="main-content" style="font-family: 'Times New Roman', Times, serif;">
    <div class="main-content-inner">
        <div class="breadcrumbs" id="breadcrumbs">
            <ul class="breadcrumb">
                <li>
                    <i class="ace-icon fa fa-home home-icon"></i>
                    <a href="#">Home</a>
                </li>
                <li class="active">Dashboard</li>
            </ul>
            <!-- /.breadcrumb -->
        </div>

        <div class="page-content">
            <div class="page-header">
                <h1>
                    Thông tin tòa nhà
                    <small>
                        <i class="ace-icon fa fa-angle-double-right"></i>
                        overview &amp; stats
                    </small>
                </h1>
            </div>
            <!-- /.page-header -->
        </div>
        <!-- /.page-content -->
        <div class="row">
            <div class="col-xs-12">
                <form:form class="form-horizontal" role="form" id="form-edit" method="GET" modelAttribute="buildingEdit"
                           action="/admin/building-edit">
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Tên tòa nhà</label>
                        <div class="col-xs-9">
                                <%--                                <input type="text" class="form-control" name="name" />--%>
                            <form:input class="form-control" path="name"/>

                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Quận</label>
                        <div class="col-xs-2">
                                <%--                                <select--%>
                                <%--                                        name="districtId"--%>
                                <%--                                        id="districtId"--%>
                                <%--                                        class="form-control"--%>
                                <%--                                >--%>
                                <%--                                    <option value="">Chọn Quận</option>--%>
                                <%--                                    <option value="1">Quận 1</option>--%>
                                <%--                                    <option value="2">Quận 2</option>--%>
                                <%--                                    <option value="4">Quận 3</option>--%>
                                <%--                                </select>--%>
                            <form:select path="district" class="form-control">
                                <form:option value="">---Chọn quận---</form:option>
                                <form:options items="${district}"/>
                            </form:select>

                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Phường</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="ward"/>--%>
                            <form:input class="form-control" path="ward"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Đường</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="street"/>--%>
                            <form:input class="form-control" path="street"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Kết cấu</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="structure"/>--%>
                            <form:input class="form-control" path="structure"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Số tầng hầm</label>
                        <div class="col-xs-9">
                                <%--                            <input type="number" class="form-control" name="numberOfBasement"/>--%>
                            <form:input class="form-control" path="numberOfBasement"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Diện tích sàn</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="floorArea"/>--%>
                            <form:input class="form-control" path="floorArea"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Hướng</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="direction"/>--%>
                            <form:input class="form-control" path="direction"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Hạng</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="level"/>--%>
                            <form:input class="form-control" path="level"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Diện tích thuê</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="rentArea"/>--%>
                            <form:input class="form-control" path="rentArea"/>

                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Giá thuê</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="rentPrice"/>--%>
                            <form:input class="form-control" path="rentPrice"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Mô tả</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="rentPriceDescription"/>--%>
                            <form:input class="form-control" path="rentPriceDescription"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Phí dịch vụ</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="serviceFee"/>--%>
                            <form:input class="form-control" path="serviceFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Phí ôtô</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="carFee"/>--%>
                            <form:input class="form-control" path="carFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Phí mô tô</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="motorbikeFee"/>--%>
                            <form:input class="form-control" path="motoFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Phí ngoài giờ</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="overtimeFee"/>--%>
                            <form:input class="form-control" path="overtimeFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Tiền điện</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="electricityFee"/>--%>
                            <form:input class="form-control" path="electricityFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Tiền nước</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="waterFee"/>--%>
                            <form:input class="form-control" path="waterFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Đặt cọc</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="deposit"/>--%>
                            <form:input class="form-control" path="deposit"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Thanh toán</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="payment"/>--%>
                            <form:input class="form-control" path="payment"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Thời hạn thuê</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="rentTime"/>--%>
                            <form:input class="form-control" path="rentTime"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Thời gian trang trí</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="decorationTime"/>--%>
                            <form:input class="form-control" path="decorationTime"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Tên quản lý</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="managerName"/>--%>
                            <form:input class="form-control" path="managerName"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">SĐT quản lý</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="managerPhoneNumber"/>--%>
                            <form:input class="form-control" path="managerPhone"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Loại tòa nhà</label>
                        <div class="col-xs-9">
                                <%--                            <label class="checkbox-inline">--%>
                                <%--                                <input type="checkbox" id="form-field-1" name="typeCode" value="nguyen-can"/>--%>
                                <%--                                Nguyên Căn--%>
                                <%--                            </label>--%>
                                <%--                            <label class="checkbox-inline">--%>
                                <%--                                <input type="checkbox" id="form-field-1" name="typeCode" value="noi-that"/>--%>
                                <%--                                Nội thất--%>
                                <%--                            </label>--%>
                                <%--                            <label class="checkbox-inline">--%>
                                <%--                                <input type="checkbox" id="form-field-1" name="typeCode" value="tang-tret"/>--%>
                                <%--                                Tầng trệt--%>
                                <%--                            </label>--%>
                            <form:checkboxes path="typeCode" items="${type}"/>
                            <span style="color:red" class="error-message" id="typeCodeError"></span>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Phí môi giới</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="brokerageFee"/>--%>
                            <form:input class="form-control" path="brokerageFee"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label">Ghi chú</label>
                        <div class="col-xs-9">
                                <%--                            <input type="text" class="form-control" name="note"/>--%>
                            <form:input class="form-control" path="note"/>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-3 control-label"></label>
                        <div class="col-xs-9">
                            <c:if test="${not empty buildingEdit.id}">
                                <button type="button" class="btn btn-warning" id="btnAddBuilding">Cập nhật thông tin
                                </button>
                            </c:if>
                            <c:if test="${empty buildingEdit.id}">
                                <button type="button" class="btn btn-primary" id="btnAddBuilding">Thêm tòa nhà</button>
                            </c:if>
                            <a href="/admin/building-list">
                                <button type="button" class="btn btn-danger">Hủy thao tác</button>
                            </a>
                        </div>
                    </div>
                    <input type="hidden" id="id" value="${buildingEdit.id}"/>
                </form:form>
            </div>
        </div>
    </div>
</div>
<!-- /.main-content -->
<script>
    var ok;

    function validateBuilding(json) {
        $('.error-message').html('');
        if (json['name'] === '') {
            ok = 0;
            $('#name').after('<span style="color:red" class="error-message" >Tên tòa nhà không được trống</span>');
        }
        if (json['district'] === '') {
            ok = 0;
            $('#district').after('<span style="color:red" class="error-message">Quận không được trống</span>');
        }
        if (json['rentArea'] === '') {
            ok = 0;
            $('#rentArea').after('<span style="color:red" class="error-message">Diện tích thuê không được trống</span>');
        }
        if (json['rentPrice'] === '') {
            ok = 0;
            $('#rentPrice').after('<span style="color:red" class="error-message">Giá thuê không được trống</span>');
        }
        if (json['typeCode'].length === 0) {
            ok = 0;
            $('#typeCodeError').html('Loại tòa nhà không được trống');
        }
    }

    $('#btnAddBuilding').click(function () {
        var formData = $('#form-edit').serializeArray();
        var json = {};
        var typeCode = [];
        $.each(formData, function (i, it) {
            if (it.name != 'typeCode') {
                json["" + it.name + ""] = it.value;
            } else {
                typeCode.push(it.value);
            }

        });
        json['typeCode'] = typeCode;
        json['id']= $('#id').val();
        ok = 1;
        validateBuilding(json);
        if (ok === 0) {
            alert("Fail!");
        } else {
            // addOrUpdateBuilding(json);
            if(json['id'] === ''){
                addBuilding(json);
            }
            else{
                updateBuilding(json);
            }
        }
        // if (json['name'] == '') {
        //     alert('Name Building Not Be Blank!');
        // } else if (json['districtId'] == '') {
        //     alert('District Not Be Blank!');
        // } else if (json['typeCode'] == '') {
        //     alert('Building Type Not Be Blank!');
        // } else {
        //     addOrUpdateBuilding(json);
        // }
    });

    // function addOrUpdateBuilding(json) {
    //     $.ajax({
    //         type: "POST",
    //         url: "/api/buildings",
    //         data: JSON.stringify(json),
    //         dataType: "json",
    //         contentType: "application/json",
    //         success: function (response) {
    //             // console.log("Success");
    //             alert(response.message);
    //         },
    //         error: function (response) {
    //             // console.log("Failed");
    //             alert(response.message);
    //         }
    //     });
    // }
    function addBuilding(json) {
        $.ajax({
            type: "POST",
            url: "/api/buildings",
            data: JSON.stringify(json),
            dataType: "json",
            contentType: "application/json",
            success: function (response) {
                // console.log("Success");
                alert(response.message);
                // alert(response.responseJSON.message);

            },
            error: function (response) {
                // console.log("Failed");
                alert(response.message);
                // alert(response.responseJSON.data.join("\n"));
                // alert(response.message);

            }
        });
    }
    function updateBuilding(json) {
        $.ajax({
            type: "PUT",
            url: "/api/buildings",
            data: JSON.stringify(json),
            dataType: "json",
            contentType: "application/json",
            success: function (response) {
                console.log("Success");
                alert(response.message);
            },
            error: function (response) {
                console.log("Failed");
                alert(response.message);
            }
        });
    }
</script>
</body>
</html>
