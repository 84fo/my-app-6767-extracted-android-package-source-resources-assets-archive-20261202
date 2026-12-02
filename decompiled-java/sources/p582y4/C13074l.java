package p582y4;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Ly4/l;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "size", "<init>", "(I)V", BuildConfig.FLAVOR, "tableIds", BuildConfig.FLAVOR, "b", "(Ljava/util/Set;)V", "Ldv/i;", BuildConfig.FLAVOR, "collector", BuildConfig.FLAVOR, "a", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "Ldv/c0;", "Ldv/c0;", "versions", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13074l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<int[]> versions;

    /* JADX INFO: renamed from: y4.l$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.ObservedTableVersions", m26366f = "InvalidationTracker.kt", m26367l = {638}, m26368m = "collect")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f47872t;

        /* JADX INFO: renamed from: v */
        public int f47874v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47872t = obj;
            this.f47874v |= Integer.MIN_VALUE;
            return C13074l.this.m49935a(null, this);
        }
    }

    public C13074l(int i10) {
        this.versions = C3941r0.m20075a(new int[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m49935a(@NotNull InterfaceC3922i<? super int[]> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f47874v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f47874v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f47872t;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f47874v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC3911c0<int[]> interfaceC3911c0 = this.versions;
            aVar.f47874v = 1;
            if (interfaceC3911c0.collect(interfaceC3922i, aVar) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        throw new C13933d();
    }

    /* JADX INFO: renamed from: b */
    public final void m49936b(@NotNull Set<Integer> tableIds) {
        int[] value;
        int[] iArr;
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        InterfaceC3911c0<int[]> interfaceC3911c0 = this.versions;
        do {
            value = interfaceC3911c0.getValue();
            int[] iArr2 = value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = tableIds.contains(Integer.valueOf(i10)) ? iArr2[i10] + 1 : iArr2[i10];
            }
        } while (!interfaceC3911c0.mo19925h(value, iArr));
    }
}
