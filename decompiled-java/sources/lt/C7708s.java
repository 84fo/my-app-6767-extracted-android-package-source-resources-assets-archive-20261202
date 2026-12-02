package lt;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: lt.s */
/* JADX INFO: loaded from: classes3.dex */
public class C7708s implements InterfaceC7707r {

    /* JADX INFO: renamed from: a */
    public final Map<C7705p, Object> f29341a = new HashMap(3);

    @Override // lt.InterfaceC7707r
    /* JADX INFO: renamed from: a */
    public <T> T mo31831a(@NonNull C7705p<T> c7705p) {
        return (T) this.f29341a.get(c7705p);
    }

    @Override // lt.InterfaceC7707r
    /* JADX INFO: renamed from: b */
    public <T> void mo31832b(@NonNull C7705p<T> c7705p, T t8) {
        if (t8 == null) {
            this.f29341a.remove(c7705p);
        } else {
            this.f29341a.put(c7705p, t8);
        }
    }
}
