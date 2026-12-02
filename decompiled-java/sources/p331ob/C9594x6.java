package p331ob;

import com.google.android.gms.internal.measurement.InterfaceC1952gd;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ob.x6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9594x6 implements InterfaceC1952gd {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f36138a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9245c7 f36139b;

    public C9594x6(C9245c7 c9245c7, String str) {
        this.f36138a = str;
        Objects.requireNonNull(c9245c7);
        this.f36139b = c9245c7;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1952gd
    /* JADX INFO: renamed from: a */
    public final String mo10631a(String str) {
        Map map = (Map) this.f36139b.m37670p().get(this.f36138a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
