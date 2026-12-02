package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1015n2;
import p605yu.C13419m;
import p605yu.C13422p;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gv.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {"Lgv/t;", BuildConfig.FLAVOR, "<init>", "()V", "Lav/n2;", "a", "()Lav/n2;", "b", "Lav/n2;", "dispatcher", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6055t {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6055t f23332a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC1015n2 dispatcher;

    static {
        C6055t c6055t = new C6055t();
        f23332a = c6055t;
        C6028f0.m26414f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = c6055t.m26518a();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1015n2 m26518a() {
        Object next;
        AbstractC1015n2 abstractC1015n2M26523e;
        try {
            List listM51132z = C13422p.m51132z(C13419m.m51110e(ServiceLoader.load(InterfaceC6053s.class, InterfaceC6053s.class.getClassLoader()).iterator()));
            Iterator it = listM51132z.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo7657c = ((InterfaceC6053s) next).mo7657c();
                    do {
                        Object next2 = it.next();
                        int iMo7657c2 = ((InterfaceC6053s) next2).mo7657c();
                        if (iMo7657c < iMo7657c2) {
                            next = next2;
                            iMo7657c = iMo7657c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC6053s interfaceC6053s = (InterfaceC6053s) next;
            if (interfaceC6053s != null && (abstractC1015n2M26523e = C6056u.m26523e(interfaceC6053s, listM51132z)) != null) {
                return abstractC1015n2M26523e;
            }
            return C6056u.m26520b(null, null, 3, null);
        } catch (Throwable th2) {
            return C6056u.m26520b(th2, null, 2, null);
        }
    }
}
