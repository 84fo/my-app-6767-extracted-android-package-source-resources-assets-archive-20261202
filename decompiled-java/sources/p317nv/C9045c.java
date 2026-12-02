package p317nv;

import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import org.jetbrains.annotations.NotNull;
import p115ew.InterfaceC4726g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nv.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lew/g;", BuildConfig.FLAVOR, "codePointLimit", BuildConfig.FLAVOR, "a", "(Lew/g;J)Z", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9045c {
    /* JADX INFO: renamed from: a */
    public static final boolean m36938a(@NotNull InterfaceC4726g interfaceC4726g, long j10) {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        try {
            InterfaceC4726g interfaceC4726gPeek = interfaceC4726g.peek();
            for (long j11 = 0; j11 < j10 && !interfaceC4726gPeek.mo22391c2(); j11++) {
                int iMo22365E2 = interfaceC4726gPeek.mo22365E2();
                if (Character.isISOControl(iMo22365E2) && !Character.isWhitespace(iMo22365E2)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
