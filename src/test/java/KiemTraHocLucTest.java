import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraHocLucTest {
    private KiemTraHocLuc kiemTraHocLuc;
    @BeforeEach
    public void Setup(){
        kiemTraHocLuc = new KiemTraHocLuc();
    }
    //HL: 0,0.1,9.9,10
    //KHL: 11
    @Test
    public void HL_0(){
        String thucTe = kiemTraHocLuc.ktHL(0);
        String mongMuon = "Yeu";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void HL_0_1(){
        String thucTe = kiemTraHocLuc.ktHL(0.1);
        String mongMuon = "Yeu";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void HL_9_9(){
        String thucTe = kiemTraHocLuc.ktHL(9.9);
        String mongMuon = "Xuat sac";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void HL_10(){
        String thucTe = kiemTraHocLuc.ktHL(10);
        String mongMuon = "Xuat sac";
        assertEquals(thucTe,mongMuon);
    }
    @Test
    public void KHL_11(){
        assertThrows(IllegalArgumentException.class, ()-> kiemTraHocLuc.ktHL(11));
    }
}