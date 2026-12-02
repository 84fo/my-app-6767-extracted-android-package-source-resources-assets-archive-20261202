package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.C4682c;
import eu.InterfaceC4681b;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p182hv.C6364a;
import p182hv.C6365b;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.r0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0087\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0015j\u0002\b\rj\u0002\b\u0010j\u0002\b\u0016¨\u0006\u0017"}, m29992d2 = {"Lav/r0;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "R", "T", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "block", "receiver", "completion", BuildConfig.FLAVOR, "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Leu/b;)V", BuildConfig.FLAVOR, "c", "()Z", "isLazy$annotations", "()V", "isLazy", "a", "d", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public enum EnumC1029r0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC6361a f4430f = C6362b.m27375a(m5928a());

    /* JADX INFO: renamed from: av.r0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4431a;

        static {
            int[] iArr = new int[EnumC1029r0.values().length];
            try {
                iArr[EnumC1029r0.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1029r0.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1029r0.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1029r0.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4431a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final <R, T> void m5929b(@NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> block, R receiver, @NotNull InterfaceC4681b<? super T> completion) {
        int i10 = a.f4431a[ordinal()];
        if (i10 == 1) {
            C6364a.m27382c(block, receiver, completion);
            return;
        }
        if (i10 == 2) {
            C4682c.m22248a(block, receiver, completion);
        } else if (i10 == 3) {
            C6365b.m27385c(block, receiver, completion);
        } else if (i10 != 4) {
            throw new C13944l();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5930c() {
        return this == LAZY;
    }
}
