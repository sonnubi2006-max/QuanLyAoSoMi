/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
import java.util.Objects;

/**
 *
 * @author THUY DUONG
 */
public class Size {
    private int id;
    private String maSize;
    private String tenSize;

    public Size() {
    }

    public Size(int id, String maSize, String tenSize) {
        this.id = id;
        this.maSize = maSize;
        this.tenSize = tenSize;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaSize() {
        return maSize;
    }

    public void setMaSize(String maSize) {
        this.maSize = maSize;
    }

    public String getTenSize() {
        return tenSize;
    }

    public void setTenSize(String tenSize) {
        this.tenSize = tenSize;
    }

    @Override
    public String toString() {
        return tenSize;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + this.id;
        hash = 31 * hash + (this.maSize != null ? this.maSize.hashCode() : 0);
        hash = 31 * hash + (this.tenSize != null ? this.tenSize.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Size other = (Size) obj;
        return this.id == other.id
                && Objects.equals(this.maSize, other.maSize)
                && Objects.equals(this.tenSize, other.tenSize);
    }
}

