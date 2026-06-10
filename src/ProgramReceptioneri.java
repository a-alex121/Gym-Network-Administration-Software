import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProgramReceptioneri {
    private Map<ZiSaptamana, List<AlocareTura>> orarSaptamanal;

    public ProgramReceptioneri(Map<ZiSaptamana, List<AlocareTura>> orarSaptamanal) {
        this.orarSaptamanal = orarSaptamanal;
    }

    public Map<ZiSaptamana, List<AlocareTura>> getOrarSaptamanal() {
        return orarSaptamanal;
    }

    public void setOrarSaptamanal(Map<ZiSaptamana, List<AlocareTura>> orarSaptamanal) {
        this.orarSaptamanal = orarSaptamanal;
    }

    public ProgramReceptioneri() {
        this.orarSaptamanal = new HashMap<>();
        for (ZiSaptamana zi : ZiSaptamana.values()) {
            this.orarSaptamanal.put(zi, new ArrayList<>());
        }
    }
}
