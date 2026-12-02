package p253kq;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kq.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u0010\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0007\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00068F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0015\u0010\fR\"\u0010\u0018\u001a\u00020\u00068F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0017\u0010\f¨\u0006\u0019"}, m29992d2 = {"Lkq/c;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "g", BuildConfig.FLAVOR, "a", "Z", "d", "()Z", "e", "(Z)V", "isSandboxModeEnabled", "Lkq/c$b;", "value", "b", "Lkq/c$b;", "()Lkq/c$b;", "debugForcedStatus", "c", "f", "simulateGovIdNfc", "setSimulateJpMyNumberNfc", "simulateJpMyNumberNfc", "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7334c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isSandboxModeEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public b debugForcedStatus = b.Passed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean simulateGovIdNfc = true;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean simulateJpMyNumberNfc = true;

    /* JADX INFO: renamed from: kq.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lkq/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lkq/c$b;", BuildConfig.FLAVOR, "a", "(Lkq/c$b;)Ljava/lang/String;", "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: kq.c$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14127a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f28361a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.Failed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.Passed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f28361a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m30759a(@NotNull b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            int i10 = C14127a.f28361a[bVar.ordinal()];
            if (i10 == 1) {
                return "failed";
            }
            if (i10 == 2) {
                return "passed";
            }
            throw new C13944l();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: kq.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"Lkq/c$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum b {
        Failed,
        Passed;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC6361a f28365d = C6362b.m27375a(m30760a());
    }

    /* JADX INFO: renamed from: kq.c$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28366a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Failed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Passed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28366a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getDebugForcedStatus() {
        return this.debugForcedStatus;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m30753b() {
        return this.isSandboxModeEnabled && this.simulateGovIdNfc;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30754c() {
        return this.isSandboxModeEnabled && this.simulateJpMyNumberNfc;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsSandboxModeEnabled() {
        return this.isSandboxModeEnabled;
    }

    /* JADX INFO: renamed from: e */
    public final void m30756e(boolean z10) {
        this.isSandboxModeEnabled = z10;
    }

    /* JADX INFO: renamed from: f */
    public final void m30757f(boolean z10) {
        this.simulateGovIdNfc = z10;
    }

    /* JADX INFO: renamed from: g */
    public final void m30758g() {
        b bVar;
        int i10 = c.f28366a[this.debugForcedStatus.ordinal()];
        if (i10 == 1) {
            bVar = b.Passed;
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            bVar = b.Failed;
        }
        this.debugForcedStatus = bVar;
    }
}
