package hm;

import com.roblox.protocols.nativeadsplatforminterface.generated.LoadAdFailureReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13944l;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: hm.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lhm/g;", "Lcom/roblox/protocols/nativeadsplatforminterface/generated/LoadAdFailureReason;", "a", "(Lhm/g;)Lcom/roblox/protocols/nativeadsplatforminterface/generated/LoadAdFailureReason;", "universalapp_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6222h {

    /* JADX INFO: renamed from: hm.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23694a;

        static {
            int[] iArr = new int[EnumC6221g.values().length];
            try {
                iArr[EnumC6221g.NOT_INSTALLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6221g.NOT_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6221g.GENERATE_SIGNAL_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6221g.SERVE_AD_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6221g.NO_FILL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC6221g.LOAD_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC6221g.TIMED_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f23694a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final LoadAdFailureReason m26910a(@Nullable EnumC6221g enumC6221g) {
        switch (enumC6221g == null ? -1 : a.f23694a[enumC6221g.ordinal()]) {
            case -1:
                return LoadAdFailureReason.UNDEFINED;
            case 0:
            default:
                throw new C13944l();
            case 1:
                return LoadAdFailureReason.NOTINSTALLED;
            case 2:
                return LoadAdFailureReason.NOTINITIALIZED;
            case 3:
                return LoadAdFailureReason.GENERATESIGNALFAILED;
            case 4:
                return LoadAdFailureReason.SERVEADFAILED;
            case 5:
                return LoadAdFailureReason.NOFILL;
            case 6:
                return LoadAdFailureReason.LOADFAILED;
            case 7:
                return LoadAdFailureReason.TIMEDOUT;
        }
    }
}
