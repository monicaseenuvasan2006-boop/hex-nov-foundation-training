import com.dao.MySampleDao;
import com.dao.impl.MySampleDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MySampleDaoTest {
    MySampleDao dao=new MySampleDaoImpl();
    @Test
    public void sum(){
        Assertions.assertEquals(9,dao.sum(4,5));
        Assertions.assertEquals(-1,dao.sum(4,-5));
        Assertions.assertEquals(-9,dao.sum(-4,-5));
    }
}
