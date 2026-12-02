package p638kotlin.collections;

import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6014k;
import gu.InterfaceC6009f;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p605yu.AbstractC13414h;
import p605yu.C13415i;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.collections.s0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aO\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0007\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {BuildConfig.FLAVOR, "size", "step", BuildConfig.FLAVOR, "a", "(II)V", "T", BuildConfig.FLAVOR, "iterator", BuildConfig.FLAVOR, "partialWindows", "reuseBuffer", BuildConfig.FLAVOR, "b", "(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7227s0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kotlin.collections.s0$a */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lyu/h;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Lyu/h;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m26366f = "SlidingWindow.kt", m26367l = {34, RequestError.NETWORK_FAILURE, 49, 55, 58}, m26368m = "invokeSuspend", m26369v = 2)
    public static final class a<T> extends AbstractC6014k implements Function2<AbstractC13414h<? super List<? extends T>>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public int f28102A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f28103B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ int f28104C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ int f28105D;

        /* JADX INFO: renamed from: E */
        public final /* synthetic */ Iterator<T> f28106E;

        /* JADX INFO: renamed from: F */
        public final /* synthetic */ boolean f28107F;

        /* JADX INFO: renamed from: G */
        public final /* synthetic */ boolean f28108G;

        /* JADX INFO: renamed from: u */
        public Object f28109u;

        /* JADX INFO: renamed from: v */
        public Object f28110v;

        /* JADX INFO: renamed from: w */
        public Object f28111w;

        /* JADX INFO: renamed from: x */
        public int f28112x;

        /* JADX INFO: renamed from: y */
        public int f28113y;

        /* JADX INFO: renamed from: z */
        public int f28114z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, int i11, Iterator<? extends T> it, boolean z10, boolean z11, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28104C = i10;
            this.f28105D = i11;
            this.f28106E = it;
            this.f28107F = z10;
            this.f28108G = z11;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f28104C, this.f28105D, this.f28106E, this.f28107F, this.f28108G, interfaceC4681b);
            aVar.f28103B = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0085  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:66:0x015a  */
        /* JADX WARN: Code duplicated, block: B:68:0x015e  */
        /* JADX WARN: Code duplicated, block: B:69:0x0160  */
        /* JADX WARN: Code duplicated, block: B:74:0x0180  */
        /* JADX WARN: Code duplicated, block: B:76:0x0186  */
        /* JADX WARN: Code duplicated, block: B:88:0x00c7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x008e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x008b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0099 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x007f A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b1 -> B:17:0x005f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0143 -> B:60:0x0146). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0177 -> B:73:0x017a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x007f
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 422
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p638kotlin.collections.C7227s0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC13414h<? super List<? extends T>> abstractC13414h, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(abstractC13414h, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m30238a(int i10, int i11) {
        String str;
        if (i10 <= 0 || i11 <= 0) {
            if (i10 != i11) {
                str = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
            } else {
                str = "size " + i10 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> Iterator<List<T>> m30239b(@NotNull Iterator<? extends T> iterator, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return !iterator.hasNext() ? C7233y.f28116a : C13415i.m51106a(new a(i10, i11, iterator, z11, z10, null));
    }
}
