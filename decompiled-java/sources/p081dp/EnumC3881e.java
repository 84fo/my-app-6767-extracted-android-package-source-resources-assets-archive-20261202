package p081dp;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p509vo.EnumC12182h3;
import p634zt.C13944l;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 dp.e, still in use, count: 1, list:
  (r0v0 dp.e) from 0x0144: INVOKE ("dl"), (r0v0 dp.e) STATIC call: zt.s.a(java.lang.Object, java.lang.Object):kotlin.Pair A[MD:<A, B>:(A, B):kotlin.Pair<A, B> (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: dp.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0005j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, m29992d2 = {"Ldp/e;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "Lvo/h3;", "c", "()Lvo/h3;", "a", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class EnumC3881e {
    DriverLicense,
    StateID,
    Keypass,
    MilitaryID,
    MyNumberCard,
    NRIC,
    OFWID,
    Passport,
    PermanentResidentCard,
    ResidencyPermit,
    StudentPermit,
    SocialSecurityID,
    UMID,
    VoterID,
    PassportCard,
    PostalID,
    Visa,
    WorkPermit,
    CitizenshipCertificate,
    ConsularID,
    ForeignerID,
    HealthInsuranceCard,
    LongTermPass,
    NBICertificate,
    PermanentAccountNumber,
    Unknown;


    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ InterfaceC6361a f16295D = C6362b.m27375a(m19836a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Map<String, EnumC3881e> f16297b = C7211k0.m30120m(C13951s.m52708a("dl", new EnumC3881e()), C13951s.m52708a("id", new EnumC3881e()), C13951s.m52708a("keyp", new EnumC3881e()), C13951s.m52708a("mid", new EnumC3881e()), C13951s.m52708a("myn", new EnumC3881e()), C13951s.m52708a("nric", new EnumC3881e()), C13951s.m52708a("ofw", new EnumC3881e()), C13951s.m52708a("pp", new EnumC3881e()), C13951s.m52708a("pr", new EnumC3881e()), C13951s.m52708a("rp", new EnumC3881e()), C13951s.m52708a("sp", new EnumC3881e()), C13951s.m52708a("sss", new EnumC3881e()), C13951s.m52708a("umid", new EnumC3881e()), C13951s.m52708a("vid", new EnumC3881e()), C13951s.m52708a("ppc", new EnumC3881e()), C13951s.m52708a("pid", new EnumC3881e()), C13951s.m52708a("visa", new EnumC3881e()), C13951s.m52708a("wp", new EnumC3881e()), C13951s.m52708a("cct", new EnumC3881e()), C13951s.m52708a("cid", new EnumC3881e()), C13951s.m52708a("foid", new EnumC3881e()), C13951s.m52708a("hic", new EnumC3881e()), C13951s.m52708a("ltpass", new EnumC3881e()), C13951s.m52708a("nbi", new EnumC3881e()), C13951s.m52708a("pan", new EnumC3881e()));

    /* JADX INFO: renamed from: dp.e$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Ldp/e$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "abbr", "Ldp/e;", "a", "(Ljava/lang/String;)Ldp/e;", "KeyAutoClassification", "Ljava/lang/String;", BuildConfig.FLAVOR, "codes", "Ljava/util/Map;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final EnumC3881e m19839a(@NotNull String abbr) {
            Intrinsics.checkNotNullParameter(abbr, "abbr");
            EnumC3881e enumC3881e = (EnumC3881e) EnumC3881e.f16297b.get(abbr);
            return enumC3881e == null ? EnumC3881e.Unknown : enumC3881e;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: dp.e$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16322a;

        static {
            int[] iArr = new int[EnumC3881e.values().length];
            try {
                iArr[EnumC3881e.DriverLicense.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3881e.StateID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3881e.Keypass.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3881e.MilitaryID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3881e.MyNumberCard.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC3881e.NRIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC3881e.OFWID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC3881e.Passport.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC3881e.PermanentResidentCard.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC3881e.ResidencyPermit.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC3881e.StudentPermit.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC3881e.SocialSecurityID.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC3881e.UMID.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC3881e.VoterID.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC3881e.PassportCard.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC3881e.PostalID.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC3881e.Visa.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC3881e.WorkPermit.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC3881e.CitizenshipCertificate.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC3881e.ConsularID.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC3881e.ForeignerID.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC3881e.HealthInsuranceCard.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC3881e.LongTermPass.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC3881e.NBICertificate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC3881e.PermanentAccountNumber.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC3881e.Unknown.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            f16322a = iArr;
        }
    }

    static {
    }

    public EnumC3881e() {
        super(str, i);
    }

    public static EnumC3881e valueOf(String str) {
        return (EnumC3881e) Enum.valueOf(EnumC3881e.class, str);
    }

    public static EnumC3881e[] values() {
        return (EnumC3881e[]) f16294C.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final EnumC12182h3 m19838c() {
        switch (b.f16322a[ordinal()]) {
            case 1:
                return EnumC12182h3.Card;
            case 2:
                return EnumC12182h3.Flag;
            case 3:
                return EnumC12182h3.Card;
            case 4:
                return EnumC12182h3.Card;
            case 5:
                return EnumC12182h3.Card;
            case 6:
                return EnumC12182h3.Card;
            case 7:
                return EnumC12182h3.Card;
            case 8:
                return EnumC12182h3.World;
            case 9:
                return EnumC12182h3.House;
            case 10:
                return EnumC12182h3.House;
            case 11:
                return EnumC12182h3.Card;
            case 12:
                return EnumC12182h3.Card;
            case 13:
                return EnumC12182h3.Card;
            case 14:
                return EnumC12182h3.Card;
            case 15:
                return EnumC12182h3.World;
            case 16:
                return EnumC12182h3.Card;
            case 17:
                return EnumC12182h3.World;
            case MlKitException.UNSUPPORTED /* 18 */:
                return EnumC12182h3.Card;
            case 19:
                return EnumC12182h3.Card;
            case 20:
                return EnumC12182h3.Card;
            case 21:
                return EnumC12182h3.Card;
            case 22:
                return EnumC12182h3.Card;
            case 23:
                return EnumC12182h3.Card;
            case 24:
                return EnumC12182h3.Card;
            case 25:
                return EnumC12182h3.Card;
            case 26:
                throw new RuntimeException("IdClass is 'UNKNOWN'.");
            default:
                throw new C13944l();
        }
    }
}
