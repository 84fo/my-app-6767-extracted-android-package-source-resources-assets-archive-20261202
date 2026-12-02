package p028b8;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: b8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1129d extends AbstractC1135j {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC1138m> f4713a;

    public C1129d(List<AbstractC1138m> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f4713a = list;
    }

    @Override // p028b8.AbstractC1135j
    @NonNull
    /* JADX INFO: renamed from: c */
    public List<AbstractC1138m> mo6362c() {
        return this.f4713a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1135j) {
            return this.f4713a.equals(((AbstractC1135j) obj).mo6362c());
        }
        return false;
    }

    public int hashCode() {
        return this.f4713a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f4713a + "}";
    }
}
