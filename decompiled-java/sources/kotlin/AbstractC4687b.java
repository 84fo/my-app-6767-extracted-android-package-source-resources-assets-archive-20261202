package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.Arrays;
import kotlin.AbstractC4691d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3937p0;
import p634zt.C13946n;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ev.b */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m29992d2 = {"Lev/b;", "Lev/d;", "S", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "e", "()Lev/d;", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "i", "(I)[Lev/d;", "d", "slot", BuildConfig.FLAVOR, "j", "(Lev/d;)V", "value", "a", "[Lev/d;", "m", "()[Lev/d;", "slots", "b", "I", "l", "()I", "nCollectors", "c", "nextIndex", "Lev/b0;", "Lev/b0;", "_subscriptionCount", "Ldv/p0;", "f", "()Ldv/p0;", "subscriptionCount", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC4687b<S extends AbstractC4691d<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public S[] slots;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int nCollectors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int nextIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public C4688b0 _subscriptionCount;

    @NotNull
    /* JADX INFO: renamed from: d */
    public final S m22252d() {
        S s8;
        C4688b0 c4688b0;
        synchronized (this) {
            try {
                S[] sArr = this.slots;
                if (sArr == null) {
                    sArr = (S[]) mo19968i(2);
                    this.slots = sArr;
                } else if (this.nCollectors >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.slots = (S[]) ((AbstractC4691d[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC4691d[]) objArrCopyOf);
                }
                int i10 = this.nextIndex;
                do {
                    s8 = sArr[i10];
                    if (s8 == null) {
                        s8 = (S) mo19967e();
                        sArr[i10] = s8;
                    }
                    i10++;
                    if (i10 >= sArr.length) {
                        i10 = 0;
                    }
                    Intrinsics.m30302d(s8, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s8.mo20026a(this));
                this.nextIndex = i10;
                this.nCollectors++;
                c4688b0 = this._subscriptionCount;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c4688b0 != null) {
            c4688b0.m22258Z(1);
        }
        return s8;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public abstract S mo19967e();

    @NotNull
    /* JADX INFO: renamed from: f */
    public final InterfaceC3937p0<Integer> m22253f() {
        C4688b0 c4688b0;
        synchronized (this) {
            c4688b0 = this._subscriptionCount;
            if (c4688b0 == null) {
                c4688b0 = new C4688b0(this.nCollectors);
                this._subscriptionCount = c4688b0;
            }
        }
        return c4688b0;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public abstract S[] mo19968i(int size);

    /* JADX INFO: renamed from: j */
    public final void m22254j(@NotNull S slot) {
        C4688b0 c4688b0;
        int i10;
        InterfaceC4681b<p638kotlin.Unit>[] interfaceC4681bArrMo20027b;
        synchronized (this) {
            try {
                int i11 = this.nCollectors - 1;
                this.nCollectors = i11;
                c4688b0 = this._subscriptionCount;
                if (i11 == 0) {
                    this.nextIndex = 0;
                }
                Intrinsics.m30302d(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                interfaceC4681bArrMo20027b = slot.mo20027b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC4681b<p638kotlin.Unit> interfaceC4681b : interfaceC4681bArrMo20027b) {
            if (interfaceC4681b != null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC4681b.resumeWith(C13946n.m52691b(p638kotlin.Unit.f28062a));
            }
        }
        if (c4688b0 != null) {
            c4688b0.m22258Z(-1);
        }
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getNCollectors() {
        return this.nCollectors;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final S[] m22256m() {
        return this.slots;
    }
}
