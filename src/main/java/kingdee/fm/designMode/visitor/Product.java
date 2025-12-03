package kingdee.fm.designMode.visitor;

import java.math.BigDecimal;
import java.util.Date;

public abstract class Product {

    private String name;

    private Date productDate;

    private BigDecimal price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getProductDate() {
        return productDate;
    }

    public void setProductDate(Date productDate) {
        this.productDate = productDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Product(String name, Date productDate, BigDecimal price){
        this.name = name;
        this.productDate = productDate;
        this.price = price;
    }
}
