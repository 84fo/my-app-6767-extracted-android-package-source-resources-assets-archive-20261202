package p113eq;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.widget.Toast;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import ls.InterfaceC7689j;
import lu.C7713c;
import lu.C7719i;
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
import to.C11430e;
import to.C11447v;

/* JADX INFO: renamed from: eq.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\"B\u008b\u0001\b\u0007\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0013\u0012\u000e\b\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020!2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, m29992d2 = {"Leq/p;", "Lln/o;", "Leq/l;", "Lls/j;", "Lg/d;", "Leq/f;", "passportNfcReaderLauncher", "Landroid/content/Context;", "context", "Lkq/c;", "sandboxFlags", "Ler/c;", "sdkFilesManager", "Lto/e;", "featureFlagManager", BuildConfig.FLAVOR, "cardAccessNumber", "Leq/b;", "mrzKey", "Leq/n;", "passportNfcStrings", BuildConfig.FLAVOR, "Leq/c;", "enabledDataGroups", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "stepStyles", BuildConfig.FLAVOR, "theme", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan$GovernmentIdNfcScanStyles;", "componentStyles", "<init>", "(Lg/d;Landroid/content/Context;Lkq/c;Ler/c;Lto/e;Ljava/lang/String;Leq/b;Leq/n;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Ljava/lang/Integer;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan$GovernmentIdNfcScanStyles;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "Ldv/h;", "run", "()Ldv/h;", "b", "Lg/d;", "c", "Landroid/content/Context;", "d", "Lkq/c;", "e", "Ler/c;", "f", "Lto/e;", "g", "Ljava/lang/String;", "h", "Leq/b;", "i", "Leq/n;", "j", "Ljava/util/List;", "k", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "l", "Ljava/lang/Integer;", "m", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan$GovernmentIdNfcScanStyles;", "nfc_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4463p implements InterfaceC7633o<AbstractC4459l>, InterfaceC7689j<AbstractC4459l> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<PassportNfcReaderConfig> passportNfcReaderLauncher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String cardAccessNumber;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final MrzKey mrzKey;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final PassportNfcStrings passportNfcStrings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<EnumC4450c> enabledDataGroups;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public final StepStyles.UiStepStyle stepStyles;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final Integer theme;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public final GovernmentIdNfcScan.GovernmentIdNfcScanStyles componentStyles;

    /* JADX INFO: renamed from: eq.p$a */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JU\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, m29992d2 = {"Leq/p$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "cardAccessNumber", "Leq/b;", "mrzKey", "Leq/n;", "passportNfcStrings", BuildConfig.FLAVOR, "Leq/c;", "enabledDataGroups", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "styles", BuildConfig.FLAVOR, "theme", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan$GovernmentIdNfcScanStyles;", "componentStyles", "Leq/p;", "a", "(Ljava/lang/String;Leq/b;Leq/n;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Ljava/lang/Integer;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan$GovernmentIdNfcScanStyles;)Leq/p;", "nfc_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C4463p mo21635a(@NotNull String cardAccessNumber, @NotNull MrzKey mrzKey, @NotNull PassportNfcStrings passportNfcStrings, @NotNull List<? extends EnumC4450c> enabledDataGroups, @Nullable StepStyles.UiStepStyle styles, @Nullable Integer theme, @Nullable GovernmentIdNfcScan.GovernmentIdNfcScanStyles componentStyles);
    }

    /* JADX INFO: renamed from: eq.p$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Leq/l;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.nfc.ScanNfcWorker$run$1", m26366f = "ScanNfcWorker.kt", m26367l = {68, 94, 98, 103}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC3922i<? super AbstractC4459l>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f18152t;

        /* JADX INFO: renamed from: u */
        public Object f18153u;

        /* JADX INFO: renamed from: v */
        public Object f18154v;

        /* JADX INFO: renamed from: w */
        public int f18155w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f18156x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = C4463p.this.new b(interfaceC4681b);
            bVar.f18156x = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00f0, code lost:
        
            if (r0.emit(r8, r17) == r2) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0180, code lost:
        
            if (p019av.C1061z0.m5964b(r6, r17) == r2) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0195, code lost:
        
            if (r0.emit(r3, r17) == r2) goto L56;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v23 */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM20019t;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f18156x;
            Object objM24843e = C5447c.m24843e();
            ?? r10 = this.f18155w;
            try {
                if (r10 != 0) {
                    if (r10 == 1) {
                        C13947o.m52701b(obj);
                        return Unit.f28062a;
                    }
                    if (r10 == 2) {
                        C13947o.m52701b(obj);
                        objM20019t = obj;
                        AbstractC4459l abstractC4459l = (AbstractC4459l) objM20019t;
                        long integer = C4463p.this.context.getResources().getInteger(C4462o.f18139a);
                        this.f18156x = interfaceC3922i;
                        this.f18152t = abstractC4459l;
                        this.f18155w = 3;
                        r10 = abstractC4459l;
                    } else if (r10 == 3) {
                        AbstractC4459l abstractC4459l2 = (AbstractC4459l) this.f18152t;
                        C13947o.m52701b(obj);
                        r10 = abstractC4459l2;
                    } else {
                        if (r10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj);
                if (C4463p.this.sandboxFlags.m30753b()) {
                    File fileM21649e = C4463p.this.sdkFilesManager.m21649e(".dat");
                    FileOutputStream fileOutputStream = new FileOutputStream(fileM21649e);
                    try {
                        C7719i.m31873k(fileM21649e, "this_is_some_fake_dg1_data", null, 2, null);
                        Unit unit = Unit.f28062a;
                        C7713c.m31849a(fileOutputStream, null);
                        File fileM21649e2 = C4463p.this.sdkFilesManager.m21649e(".dat");
                        FileOutputStream fileOutputStream2 = new FileOutputStream(fileM21649e2);
                        try {
                            C7719i.m31873k(fileM21649e2, "this_is_some_fake_dg2_data", null, 2, null);
                            C7713c.m31849a(fileOutputStream2, null);
                            File fileM21649e3 = C4463p.this.sdkFilesManager.m21649e(".dat");
                            FileOutputStream fileOutputStream3 = new FileOutputStream(fileM21649e3);
                            try {
                                C7719i.m31873k(fileM21649e3, "this_is_some_fake_sod_data", null, 2, null);
                                C7713c.m31849a(fileOutputStream3, null);
                                Toast.makeText(C4463p.this.context, "Using simulated government ID NFC data", 0).show();
                                AbstractC4459l.f fVar = new AbstractC4459l.f(Uri.fromFile(fileM21649e), Uri.fromFile(fileM21649e2), Uri.fromFile(fileM21649e3), EnumC4448a.NotRequested, C4463p.this.passportNfcStrings.getSuccessfulScanTransitionComponentName());
                                this.f18156x = C6015l.m26378a(interfaceC3922i);
                                this.f18152t = C6015l.m26378a(fileM21649e);
                                this.f18153u = C6015l.m26378a(fileM21649e2);
                                this.f18154v = C6015l.m26378a(fileM21649e3);
                                this.f18155w = 1;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    C7713c.m31849a(fileOutputStream3, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                C7713c.m31849a(fileOutputStream2, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            C7713c.m31849a(fileOutputStream, th6);
                            throw th7;
                        }
                    }
                } else {
                    C4463p.this.passportNfcReaderLauncher.m24957b(new PassportNfcReaderConfig(C4463p.this.cardAccessNumber, C4463p.this.mrzKey, C4463p.this.passportNfcStrings, C4463p.this.enabledDataGroups, C4463p.this.theme, C4463p.this.stepStyles, C4463p.this.componentStyles, C4463p.this.featureFlagManager.m44600a(C11447v.f42066a)));
                    C4460m c4460m = new C4460m();
                    this.f18156x = interfaceC3922i;
                    this.f18155w = 2;
                    objM20019t = C3924j.m20019t(c4460m, this);
                    if (objM20019t != objM24843e) {
                        AbstractC4459l abstractC4459l3 = (AbstractC4459l) objM20019t;
                        long integer2 = C4463p.this.context.getResources().getInteger(C4462o.f18139a);
                        this.f18156x = interfaceC3922i;
                        this.f18152t = abstractC4459l3;
                        this.f18155w = 3;
                        r10 = abstractC4459l3;
                    }
                }
                return objM24843e;
            } catch (Resources.NotFoundException unused) {
            }
            this.f18156x = C6015l.m26378a(interfaceC3922i);
            this.f18152t = C6015l.m26378a(r10);
            this.f18155w = 4;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super AbstractC4459l> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4463p(@NotNull AbstractC5477d<PassportNfcReaderConfig> passportNfcReaderLauncher, @NotNull Context context, @NotNull C7334c sandboxFlags, @NotNull C4468c sdkFilesManager, @NotNull C11430e featureFlagManager, @NotNull String cardAccessNumber, @NotNull MrzKey mrzKey, @NotNull PassportNfcStrings passportNfcStrings, @NotNull List<? extends EnumC4450c> enabledDataGroups, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, @Nullable GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles) {
        Intrinsics.checkNotNullParameter(passportNfcReaderLauncher, "passportNfcReaderLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(cardAccessNumber, "cardAccessNumber");
        Intrinsics.checkNotNullParameter(mrzKey, "mrzKey");
        Intrinsics.checkNotNullParameter(passportNfcStrings, "passportNfcStrings");
        Intrinsics.checkNotNullParameter(enabledDataGroups, "enabledDataGroups");
        this.passportNfcReaderLauncher = passportNfcReaderLauncher;
        this.context = context;
        this.sandboxFlags = sandboxFlags;
        this.sdkFilesManager = sdkFilesManager;
        this.featureFlagManager = featureFlagManager;
        this.cardAccessNumber = cardAccessNumber;
        this.mrzKey = mrzKey;
        this.passportNfcStrings = passportNfcStrings;
        this.enabledDataGroups = enabledDataGroups;
        this.stepStyles = uiStepStyle;
        this.theme = num;
        this.componentStyles = governmentIdNfcScanStyles;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker instanceof C4463p;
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
    public InterfaceC3920h<AbstractC4459l> run() {
        return C3924j.m20022w(new b(null));
    }
}
