package p630zp;

import android.content.Context;
import android.content.res.Resources;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p253kq.C7334c;
import p277ln.InterfaceC7633o;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zp.u */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001cBw\b\u0007\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00172\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m29992d2 = {"Lzp/u;", "Lln/o;", "Lzp/i;", "Lls/j;", "Lg/d;", "Lzp/c;", "jpMyNumberNfcReaderLauncher", "Landroid/content/Context;", "context", "Lkq/c;", "sandboxFlags", "Lzp/r;", "validOperation", "Lzp/p;", "strings", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$TransitionComponents;", "transitionComponents", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$JpMyNumberNfcScanStyles;", "componentStyles", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "stepStyles", BuildConfig.FLAVOR, "theme", BuildConfig.FLAVOR, "preferVendorMocks", "<init>", "(Lg/d;Landroid/content/Context;Lkq/c;Lzp/r;Lzp/p;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$TransitionComponents;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$JpMyNumberNfcScanStyles;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Ljava/lang/Integer;Z)V", "otherWorker", "a", "(Lln/o;)Z", "Ldv/h;", "run", "()Ldv/h;", "b", "Lg/d;", "c", "Landroid/content/Context;", "d", "Lkq/c;", "e", "Lzp/r;", "f", "Lzp/p;", "g", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$TransitionComponents;", "h", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$JpMyNumberNfcScanStyles;", "i", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "j", "Ljava/lang/Integer;", "k", "Z", "jp-my-number_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13906u implements InterfaceC7633o<AbstractC13894i>, InterfaceC7689j<AbstractC13894i> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<JpMyNumberNfcReaderConfig> jpMyNumberNfcReaderLauncher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final JpMyNumberNfcValidOperation validOperation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final JpMyNumberNfcStrings strings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final JpMyNumberNfcScan.TransitionComponents transitionComponents;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final JpMyNumberNfcScan.JpMyNumberNfcScanStyles componentStyles;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final StepStyles.UiStepStyle stepStyles;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final Integer theme;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean preferVendorMocks;

    /* JADX INFO: renamed from: zp.u$a */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JQ\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, m29992d2 = {"Lzp/u$a;", BuildConfig.FLAVOR, "Lzp/r;", "validOperation", "Lzp/p;", "strings", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$TransitionComponents;", "transitionComponents", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$JpMyNumberNfcScanStyles;", "componentStyles", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "stepStyles", BuildConfig.FLAVOR, "theme", BuildConfig.FLAVOR, "preferVendorMocks", "Lzp/u;", "a", "(Lzp/r;Lzp/p;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$TransitionComponents;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$JpMyNumberNfcScanStyles;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Ljava/lang/Integer;Z)Lzp/u;", "jp-my-number_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C13906u mo52600a(@NotNull JpMyNumberNfcValidOperation validOperation, @NotNull JpMyNumberNfcStrings strings, @Nullable JpMyNumberNfcScan.TransitionComponents transitionComponents, @Nullable JpMyNumberNfcScan.JpMyNumberNfcScanStyles componentStyles, @Nullable StepStyles.UiStepStyle stepStyles, @Nullable Integer theme, boolean preferVendorMocks);
    }

    /* JADX INFO: renamed from: zp.u$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lzp/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.jpmynumber.ScanJpMyNumberNfcWorker$run$1", m26366f = "ScanJpMyNumberNfcWorker.kt", m26367l = {65, 69, 78}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC3922i<? super AbstractC13894i>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f50487t;

        /* JADX INFO: renamed from: u */
        public Object f50488u;

        /* JADX INFO: renamed from: v */
        public int f50489v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f50490w;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = C13906u.this.new b(interfaceC4681b);
            bVar.f50490w = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00f9, code lost:
        
            if (p019av.C1061z0.m5964b(r5, r14) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0116, code lost:
        
            if (r0.emit(r2, r14) == r1) goto L33;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC13898m enumC13898m;
            EnumC13898m enumC13898m2;
            AbstractC13894i abstractC13894i;
            EnumC13898m enumC13898m3;
            AbstractC13894i abstractC13894i2;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f50490w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f50489v;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C13899n.f50444a.m52567a(new C13899n.a(C13906u.this.validOperation.m52586d(), C13906u.this.validOperation.getNonce(), C13906u.this.validOperation.getHashAlgorithm()));
                    if (C13906u.this.sandboxFlags.m30754c()) {
                        enumC13898m = C13906u.this.preferVendorMocks ? EnumC13898m.FAKE_POCKET_SIGN : EnumC13898m.FAKE_DEFAULT;
                    } else {
                        enumC13898m = EnumC13898m.REAL;
                    }
                    EnumC13898m enumC13898m4 = enumC13898m;
                    C13906u.this.jpMyNumberNfcReaderLauncher.m24957b(new JpMyNumberNfcReaderConfig(C13906u.this.validOperation.getOperation(), C13906u.this.strings, C13906u.this.transitionComponents, C13906u.this.componentStyles, C13906u.this.stepStyles, C13906u.this.theme, enumC13898m4));
                    C13895j c13895j = new C13895j();
                    this.f50490w = interfaceC3922i;
                    this.f50487t = C6015l.m26378a(enumC13898m4);
                    this.f50489v = 1;
                    obj = C3924j.m20019t(c13895j, this);
                    if (obj != objM24843e) {
                        enumC13898m2 = enumC13898m4;
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    enumC13898m2 = (EnumC13898m) this.f50487t;
                    C13947o.m52701b(obj);
                } else if (i10 == 2) {
                    abstractC13894i2 = (AbstractC13894i) this.f50488u;
                    enumC13898m3 = (EnumC13898m) this.f50487t;
                    try {
                        C13947o.m52701b(obj);
                    } catch (Resources.NotFoundException unused) {
                    }
                    this.f50490w = C6015l.m26378a(interfaceC3922i);
                    this.f50487t = C6015l.m26378a(enumC13898m3);
                    this.f50488u = C6015l.m26378a(abstractC13894i2);
                    this.f50489v = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
                long integer = C13906u.this.context.getResources().getInteger(C13904s.f50475a);
                this.f50490w = interfaceC3922i;
                this.f50487t = C6015l.m26378a(enumC13898m2);
                this.f50488u = abstractC13894i;
                this.f50489v = 2;
            } catch (Resources.NotFoundException unused2) {
            }
            abstractC13894i = (AbstractC13894i) obj;
            enumC13898m3 = enumC13898m2;
            abstractC13894i2 = abstractC13894i;
            this.f50490w = C6015l.m26378a(interfaceC3922i);
            this.f50487t = C6015l.m26378a(enumC13898m3);
            this.f50488u = C6015l.m26378a(abstractC13894i2);
            this.f50489v = 3;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super AbstractC13894i> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C13906u(@NotNull AbstractC5477d<JpMyNumberNfcReaderConfig> jpMyNumberNfcReaderLauncher, @NotNull Context context, @NotNull C7334c sandboxFlags, @NotNull JpMyNumberNfcValidOperation validOperation, @NotNull JpMyNumberNfcStrings strings, @Nullable JpMyNumberNfcScan.TransitionComponents transitionComponents, @Nullable JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, boolean z10) {
        Intrinsics.checkNotNullParameter(jpMyNumberNfcReaderLauncher, "jpMyNumberNfcReaderLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(validOperation, "validOperation");
        Intrinsics.checkNotNullParameter(strings, "strings");
        this.jpMyNumberNfcReaderLauncher = jpMyNumberNfcReaderLauncher;
        this.context = context;
        this.sandboxFlags = sandboxFlags;
        this.validOperation = validOperation;
        this.strings = strings;
        this.transitionComponents = transitionComponents;
        this.componentStyles = jpMyNumberNfcScanStyles;
        this.stepStyles = uiStepStyle;
        this.theme = num;
        this.preferVendorMocks = z10;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker instanceof C13906u;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16664c(interfaceC7689j);
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<AbstractC13894i> run() {
        return C3924j.m20022w(new b(null));
    }
}
