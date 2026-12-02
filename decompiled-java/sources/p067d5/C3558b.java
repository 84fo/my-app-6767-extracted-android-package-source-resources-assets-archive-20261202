package p067d5;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: d5.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Lg5/b;", "connection", BuildConfig.FLAVOR, "a", "(Lg5/b;)V", "room-runtime"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "androidx/room/util/DBUtil")
public final /* synthetic */ class C3558b {
    /* JADX INFO: renamed from: a */
    public static final void m18994a(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List listM30200c = C7218o.m30200c();
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC5641dMo225w3.mo233n3()) {
            try {
                listM30200c.add(interfaceC5641dMo225w3.mo230I2(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(interfaceC5641dMo225w3, th2);
                    throw th3;
                }
            }
        }
        Unit unit = Unit.f28062a;
        C9042a.m36932a(interfaceC5641dMo225w3, null);
        for (String str : C7218o.m30198a(listM30200c)) {
            if (C7318x.m30637T(str, "room_fts_content_sync_", false, 2, null)) {
                C5638a.m25523a(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
