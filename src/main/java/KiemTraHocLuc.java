public class KiemTraHocLuc {
    public String ktHL(double diemtb){
        if(diemtb <0 || diemtb>10){
            throw new IllegalArgumentException("Diem khong hop le");
        } else if( diemtb >= 8){
            return "Xuat sac";
        } else if (diemtb >=6){
            return "Gioi";
        } else if( diemtb >= 4){
            return "Kha";
        } else return "Yeu";
    }
}
