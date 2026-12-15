import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsbh = new ArrayList<>();
    public void Validate(BaiHat bh){
        if(bh == null){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(bh.getMa() == null || bh.getMa().trim().isEmpty()||
        bh.getTen() == null || bh.getTen().trim().isEmpty() ||
        bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()||
        bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(bh.getThoiLuong() <2.5 || bh.getThoiLuong() > 7){
            throw new IllegalArgumentException("Thoi luong khong hop le");
        }
    }
    public boolean add(BaiHat bh){
        Validate(bh);
        for(BaiHat bhh : dsbh){
            if(bhh.getMa().equals(bh.getMa())){
                throw new IllegalArgumentException("Ma trung");
            }
        }
        return dsbh.add(bh);
    }
    public boolean sua(BaiHat bh){
        Validate(bh);
        for (BaiHat bhh : dsbh){
            if(bhh.getMa().equals(bh.getMa())){
                bhh.setThoiLuong(bh.getThoiLuong());
                bhh.setTen(bh.getTen());
                bhh.setTenCaSi(bh.getTenCaSi());
                bhh.setTheLoai(bh.getTheLoai());
            } else {
                throw new IllegalArgumentException("Khong tim thay ma");
            }
        }
        return true;
    }
}
