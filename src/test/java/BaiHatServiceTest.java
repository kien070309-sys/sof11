import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service = new BaiHatService();
    @BeforeEach
    public void SetUP(){
        service = new BaiHatService();
        service.add(new BaiHat("BH001","Song","Jack",5,"Hai"));
    }
    @Test
    public void HL2_6(){
       BaiHat bh =  new BaiHat("BH001","Song","Jack",2.6f,"Kick");
        assertTrue(service.sua(bh));
    }
    @Test
    public void HL6_9(){
        BaiHat bh =  new BaiHat("BH001","Song","Jack",6.9f,"Kick");
        assertTrue(service.sua(bh));
    }
    @Test
    public void HL7(){
        BaiHat bh =  new BaiHat("BH001","Song","Jack",7,"Kick");
        assertTrue(service.sua(bh));
    }
    @Test
    public void HL2_5(){
        BaiHat bh =  new BaiHat("BH001","Song","Jack",2.5f,"Kick");
        assertTrue(service.sua(bh));
    }
    @Test
    public void KHL_1(){
        BaiHat bh =  new BaiHat("BH001","Song","Jack",1,"Kick");
        assertThrows(IllegalArgumentException.class, ()-> service.sua(bh));
    }
}