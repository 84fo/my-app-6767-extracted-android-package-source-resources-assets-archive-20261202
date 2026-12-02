package p509vo;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.government_id.CapturePageConfig;
import com.withpersona.sdk2.inquiry.network.dto.government_id.Id;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081dp.EnumC3881e;
import p539wo.C12637a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AamvaExtraction;
import sn.AbstractC11019e;
import sn.AbstractC11025g;
import sn.AutoCaptureRuleSet;
import sn.ExtractedTexts;

/* JADX INFO: renamed from: vo.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a5\u0010\u000e\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!\u001a\u0015\u0010$\u001a\u0004\u0018\u00010#*\u00020\"H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010,\u001a\u00020+*\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/\u001a)\u00101\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b1\u00102\u001a\u0011\u00105\u001a\u000204*\u000203¢\u0006\u0004\b5\u00106\u001a\u0011\u00108\u001a\u000204*\u000207¢\u0006\u0004\b8\u00109\u001a\u001b\u0010<\u001a\u00020;*\u0004\u0018\u00010:2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b<\u0010=¨\u0006>"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id;", BuildConfig.FLAVOR, "countryCode", BuildConfig.FLAVOR, "defaultManualCaptureDelayMs", "Lvo/d3;", "o", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id;Ljava/lang/String;J)Lvo/d3;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig;", "Lvo/d3$e;", "side", "Ldp/e;", Payload.TYPE, "Lvo/d3$c;", "h", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig;Lvo/d3$e;Ldp/e;Ljava/lang/String;J)Lvo/d3$c;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$AutoCaptureConfig;", "Lvo/d3$a;", "g", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$AutoCaptureConfig;)Lvo/d3$a;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$ManualCaptureConfig;", "defaultManualCaptureDelay", "Lvo/d3$d;", "i", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$ManualCaptureConfig;J)Lvo/d3$d;", "b", "(J)Lvo/d3$d;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$RuleSet;", "Lsn/f;", "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$RuleSet;)Lsn/f;", BuildConfig.FLAVOR, "d", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$RuleSet;)Z", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$Rule;", "Lsn/e;", "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$Rule;)Lsn/e;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$OverlayConfig;", "Lvo/y3$f;", "j", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig$OverlayConfig;)Lvo/y3$f;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id$IdLocalIcon;", "Lvo/h3;", "n", "(Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id$IdLocalIcon;)Lvo/h3;", "a", "(Lvo/d3$e;)Lvo/d3$a;", "currentSide", "c", "(Ldp/e;Lvo/d3$e;Ljava/lang/String;)Lvo/y3$f;", "Lsn/e0;", "Lvo/r;", "m", "(Lsn/e0;)Lvo/r;", "Lsn/g;", "l", "(Lsn/g;)Lvo/r;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AutoClassificationConfig;", "Lwo/a;", "k", "(Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AutoClassificationConfig;J)Lwo/a;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12178h {

    /* JADX INFO: renamed from: vo.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44522a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f44523b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f44524c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f44525d;

        static {
            int[] iArr = new int[CapturePageConfig.RuleType.values().length];
            try {
                iArr[CapturePageConfig.RuleType.ID_FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapturePageConfig.RuleType.ID_FRONT_OR_BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapturePageConfig.RuleType.BARCODE_PDF417.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CapturePageConfig.RuleType.PASSPORT_MRZ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CapturePageConfig.RuleType.TEXT_EXTRACTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f44522a = iArr;
            int[] iArr2 = new int[CapturePageConfig.OverlayLocalIcon.values().length];
            try {
                iArr2[CapturePageConfig.OverlayLocalIcon.BARCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CapturePageConfig.OverlayLocalIcon.PASSPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CapturePageConfig.OverlayLocalIcon.ID_FRONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CapturePageConfig.OverlayLocalIcon.ID_BACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CapturePageConfig.OverlayLocalIcon.CORNERS_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CapturePageConfig.OverlayLocalIcon.EMPTY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            f44523b = iArr2;
            int[] iArr3 = new int[Id.IdLocalIcon.values().length];
            try {
                iArr3[Id.IdLocalIcon.WORLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Id.IdLocalIcon.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Id.IdLocalIcon.FLAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Id.IdLocalIcon.HOUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            f44524c = iArr3;
            int[] iArr4 = new int[IdConfig.e.values().length];
            try {
                iArr4[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[IdConfig.e.Back.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[IdConfig.e.BarcodePdf417.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[IdConfig.e.FrontOrBack.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[IdConfig.e.PassportSignature.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            f44525d = iArr4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final IdConfig.AutoCaptureConfig m47168a(IdConfig.e eVar) {
        int i10 = a.f44525d[eVar.ordinal()];
        if (i10 == 1) {
            return new IdConfig.AutoCaptureConfig(new AutoCaptureRuleSet(C7218o.m30201d(new AbstractC11019e.FrontRule(false, 1, null))));
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                return new IdConfig.AutoCaptureConfig(new AutoCaptureRuleSet(C7218o.m30201d(new AbstractC11019e.FrontOrBackRule(false, 1, null))));
            }
            if (i10 == 5) {
                return new IdConfig.AutoCaptureConfig(null, 1, null);
            }
            throw new C13944l();
        }
        return new IdConfig.AutoCaptureConfig(new AutoCaptureRuleSet(C7218o.m30201d(new AbstractC11019e.BarcodePdf417Rule(false, 1, null))));
    }

    /* JADX INFO: renamed from: b */
    public static final IdConfig.ManualCaptureConfig m47169b(long j10) {
        return new IdConfig.ManualCaptureConfig(true, j10);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC12267y3.f m47170c(EnumC3881e enumC3881e, IdConfig.e eVar, String str) {
        if (eVar == IdConfig.e.BarcodePdf417) {
            return InterfaceC12267y3.f.a.f45127a;
        }
        if (eVar == IdConfig.e.PassportSignature) {
            return InterfaceC12267y3.f.C14263f.f45133a;
        }
        EnumC3881e enumC3881e2 = EnumC3881e.DriverLicense;
        if (enumC3881e == enumC3881e2 && eVar == IdConfig.e.Back && Intrinsics.m30301c(str, "US")) {
            return InterfaceC12267y3.f.a.f45127a;
        }
        if (enumC3881e != EnumC3881e.Passport && enumC3881e != EnumC3881e.Visa) {
            if (enumC3881e != enumC3881e2 && enumC3881e != EnumC3881e.StateID && enumC3881e != EnumC3881e.ResidencyPermit) {
                return InterfaceC12267y3.f.C14263f.f45133a;
            }
            return InterfaceC12267y3.f.d.f45131a;
        }
        return InterfaceC12267y3.f.e.f45132a;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m47171d(CapturePageConfig.RuleSet ruleSet) {
        boolean z10;
        boolean z11;
        List<CapturePageConfig.Rule> rules = ruleSet.getRules();
        if (rules != null) {
            z10 = true;
            z11 = false;
            for (CapturePageConfig.Rule rule : rules) {
                if (Intrinsics.m30301c(rule.isRequired(), Boolean.TRUE) && rule.getType() == null) {
                    z10 = false;
                } else if (rule.getType() != null) {
                    z11 = true;
                }
            }
        } else {
            z10 = true;
            z11 = false;
        }
        return z10 && z11;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC11019e m47172e(CapturePageConfig.Rule rule) {
        CapturePageConfig.RuleType type = rule.getType();
        int i10 = type == null ? -1 : a.f44522a[type.ordinal()];
        if (i10 == -1) {
            return null;
        }
        if (i10 == 1) {
            return new AbstractC11019e.FrontRule(Intrinsics.m30301c(rule.isRequired(), Boolean.TRUE));
        }
        if (i10 == 2) {
            return new AbstractC11019e.FrontOrBackRule(Intrinsics.m30301c(rule.isRequired(), Boolean.TRUE));
        }
        if (i10 == 3) {
            return new AbstractC11019e.BarcodePdf417Rule(Intrinsics.m30301c(rule.isRequired(), Boolean.TRUE));
        }
        if (i10 == 4) {
            return new AbstractC11019e.MrzRule(Intrinsics.m30301c(rule.isRequired(), Boolean.TRUE));
        }
        if (i10 == 5) {
            return new AbstractC11019e.TextExtractionRule(Intrinsics.m30301c(rule.isRequired(), Boolean.TRUE));
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: f */
    public static final AutoCaptureRuleSet m47173f(CapturePageConfig.RuleSet ruleSet) {
        List listM30215k;
        List<CapturePageConfig.Rule> rules = ruleSet.getRules();
        if (rules != null) {
            listM30215k = new ArrayList();
            Iterator<T> it = rules.iterator();
            while (it.hasNext()) {
                AbstractC11019e abstractC11019eM47172e = m47172e((CapturePageConfig.Rule) it.next());
                if (abstractC11019eM47172e != null) {
                    listM30215k.add(abstractC11019eM47172e);
                }
            }
        } else {
            listM30215k = C7220p.m30215k();
        }
        return new AutoCaptureRuleSet(listM30215k);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final IdConfig.AutoCaptureConfig m47174g(@NotNull CapturePageConfig.AutoCaptureConfig autoCaptureConfig) {
        Object next;
        Intrinsics.checkNotNullParameter(autoCaptureConfig, "<this>");
        List<CapturePageConfig.RuleSet> ruleSets = autoCaptureConfig.getRuleSets();
        if (ruleSets == null) {
            return null;
        }
        if (ruleSets.isEmpty()) {
            return new IdConfig.AutoCaptureConfig(null, 1, null);
        }
        Iterator<T> it = ruleSets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m47171d((CapturePageConfig.RuleSet) next));
        CapturePageConfig.RuleSet ruleSet = (CapturePageConfig.RuleSet) next;
        return ruleSet == null ? new IdConfig.AutoCaptureConfig(null, 1, null) : new IdConfig.AutoCaptureConfig(m47173f(ruleSet));
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public static final IdConfig.IdSideConfig m47175h(@Nullable CapturePageConfig capturePageConfig, @NotNull IdConfig.e side, @NotNull EnumC3881e type, @NotNull String countryCode, long j10) {
        IdConfig.AutoCaptureConfig autoCaptureConfigM47168a;
        IdConfig.ManualCaptureConfig manualCaptureConfigM47169b;
        InterfaceC12267y3.f fVarM47170c;
        CapturePageConfig.OverlayConfig overlay;
        CapturePageConfig.ManualCaptureConfig manualCaptureConfig;
        CapturePageConfig.AutoCaptureConfig autoCaptureConfig;
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        if (capturePageConfig == null || (autoCaptureConfig = capturePageConfig.getAutoCaptureConfig()) == null || (autoCaptureConfigM47168a = m47174g(autoCaptureConfig)) == null) {
            autoCaptureConfigM47168a = m47168a(side);
        }
        if (capturePageConfig == null || (manualCaptureConfig = capturePageConfig.getManualCaptureConfig()) == null || (manualCaptureConfigM47169b = m47176i(manualCaptureConfig, j10)) == null) {
            manualCaptureConfigM47169b = m47169b(j10);
        }
        IdConfig.ManualCaptureConfig manualCaptureConfig2 = manualCaptureConfigM47169b;
        if (autoCaptureConfigM47168a.getRuleSet().m43420a().isEmpty() && !manualCaptureConfig2.getIsEnabled()) {
            return null;
        }
        String key = side.getKey();
        if (capturePageConfig == null || (overlay = capturePageConfig.getOverlay()) == null || (fVarM47170c = m47177j(overlay)) == null) {
            fVarM47170c = m47170c(type, side, countryCode);
        }
        return new IdConfig.IdSideConfig(key, side, fVarM47170c, autoCaptureConfigM47168a, manualCaptureConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final IdConfig.ManualCaptureConfig m47176i(@NotNull CapturePageConfig.ManualCaptureConfig manualCaptureConfig, long j10) {
        Intrinsics.checkNotNullParameter(manualCaptureConfig, "<this>");
        Boolean boolIsEnabled = manualCaptureConfig.isEnabled();
        boolean zBooleanValue = boolIsEnabled != null ? boolIsEnabled.booleanValue() : true;
        Long delayMs = manualCaptureConfig.getDelayMs();
        if (delayMs != null) {
            j10 = delayMs.longValue();
        }
        return new IdConfig.ManualCaptureConfig(zBooleanValue, j10);
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC12267y3.f m47177j(CapturePageConfig.OverlayConfig overlayConfig) {
        RemoteImage overlay = overlayConfig.getOverlay();
        if (overlay != null) {
            return new InterfaceC12267y3.f.c(overlay);
        }
        CapturePageConfig.OverlayLocalIcon overlayFallback = overlayConfig.getOverlayFallback();
        switch (overlayFallback == null ? -1 : a.f44523b[overlayFallback.ordinal()]) {
            case -1:
                return InterfaceC12267y3.f.C14263f.f45133a;
            case 0:
            default:
                throw new C13944l();
            case 1:
                return InterfaceC12267y3.f.a.f45127a;
            case 2:
                return InterfaceC12267y3.f.e.f45132a;
            case 3:
                return InterfaceC12267y3.f.d.f45131a;
            case 4:
                return InterfaceC12267y3.f.a.f45127a;
            case 5:
                return InterfaceC12267y3.f.b.f45128a;
            case 6:
                return InterfaceC12267y3.f.C14263f.f45133a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final C12637a m47178k(@Nullable NextStep.GovernmentId.AutoClassificationConfig autoClassificationConfig, long j10) {
        CapturePageConfig capturePageConfig;
        C12637a.Companion companion = C12637a.INSTANCE;
        IdConfig.IdSideConfig idSideConfigM47175h = null;
        Boolean boolIsEnabled = autoClassificationConfig != null ? autoClassificationConfig.isEnabled() : null;
        Boolean extractTextFromImage = autoClassificationConfig != null ? autoClassificationConfig.getExtractTextFromImage() : null;
        if (autoClassificationConfig != null && (capturePageConfig = autoClassificationConfig.getCapturePageConfig()) != null) {
            idSideConfigM47175h = m47175h(capturePageConfig, IdConfig.e.Front, EnumC3881e.Unknown, BuildConfig.FLAVOR, j10);
        }
        return companion.m48306b(boolIsEnabled, extractTextFromImage, idSideConfigM47175h);
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static final GovernmentIdDetails m47179l(@NotNull AbstractC11025g abstractC11025g) {
        Intrinsics.checkNotNullParameter(abstractC11025g, "<this>");
        if (abstractC11025g instanceof AbstractC11025g.MrzBarcodeInfo) {
            AbstractC11025g.MrzBarcodeInfo mrzBarcodeInfo = (AbstractC11025g.MrzBarcodeInfo) abstractC11025g;
            return new GovernmentIdDetails(mrzBarcodeInfo.getBirthdate(), mrzBarcodeInfo.getExpirationDate());
        }
        if (!(abstractC11025g instanceof AbstractC11025g.Pdf417BarcodeInfo)) {
            throw new C13944l();
        }
        AbstractC11025g.Pdf417BarcodeInfo pdf417BarcodeInfo = (AbstractC11025g.Pdf417BarcodeInfo) abstractC11025g;
        AamvaExtraction aamvaExtractionM43452b = pdf417BarcodeInfo.m43452b();
        Date birthdate = aamvaExtractionM43452b != null ? aamvaExtractionM43452b.getBirthdate() : null;
        AamvaExtraction aamvaExtractionM43452b2 = pdf417BarcodeInfo.m43452b();
        return new GovernmentIdDetails(birthdate, aamvaExtractionM43452b2 != null ? aamvaExtractionM43452b2.getExpirationDate() : null);
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final GovernmentIdDetails m47180m(@NotNull ExtractedTexts extractedTexts) {
        Intrinsics.checkNotNullParameter(extractedTexts, "<this>");
        return new GovernmentIdDetails(extractedTexts.getDateOfBirth(), extractedTexts.getExpirationDate());
    }

    /* JADX INFO: renamed from: n */
    public static final EnumC12182h3 m47181n(Id.IdLocalIcon idLocalIcon) {
        int i10 = idLocalIcon == null ? -1 : a.f44524c[idLocalIcon.ordinal()];
        if (i10 == -1) {
            return EnumC12182h3.Card;
        }
        if (i10 == 1) {
            return EnumC12182h3.World;
        }
        if (i10 == 2) {
            return EnumC12182h3.Card;
        }
        if (i10 == 3) {
            return EnumC12182h3.Flag;
        }
        if (i10 == 4) {
            return EnumC12182h3.House;
        }
        throw new C13944l();
    }

    @Nullable
    /* JADX INFO: renamed from: o */
    public static final IdConfig m47182o(@NotNull Id id2, @NotNull String countryCode, long j10) {
        EnumC12182h3 enumC12182h3M19838c;
        String str;
        long j11;
        IdConfig.IdSideConfig idSideConfigM47175h;
        Intrinsics.checkNotNullParameter(id2, "<this>");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        EnumC3881e enumC3881eM19839a = EnumC3881e.INSTANCE.m19839a(id2.getClass());
        if (enumC3881eM19839a == EnumC3881e.Unknown && !id2.isDynamicGovId()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<CapturePageConfig> capturePageConfigs = id2.getCapturePageConfigs();
        if (capturePageConfigs != null) {
            for (CapturePageConfig capturePageConfig : capturePageConfigs) {
                String side = capturePageConfig.getSide();
                if (side != null) {
                    linkedHashMap.put(side, capturePageConfig);
                }
            }
        }
        List<String> requiresSides = id2.getRequiresSides();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(requiresSides, 10));
        for (String str2 : requiresSides) {
            IdConfig.e eVarM47148a = IdConfig.e.INSTANCE.m47148a(str2);
            if (eVarM47148a == null || (idSideConfigM47175h = m47175h((CapturePageConfig) linkedHashMap.get(str2), eVarM47148a, enumC3881eM19839a, (str = countryCode), (j11 = j10))) == null) {
                return null;
            }
            arrayList.add(idSideConfigM47175h);
            countryCode = str;
            j10 = j11;
        }
        String str3 = id2.getClass();
        if (id2.isDynamicGovId()) {
            Id.IdIcon icon = id2.getIcon();
            enumC12182h3M19838c = m47181n(icon != null ? icon.getIconFallback() : null);
        } else {
            enumC12182h3M19838c = enumC3881eM19839a.m19838c();
        }
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(new AbstractC12187i3.SideIdPart(((IdConfig.IdSideConfig) obj).getSide()));
        }
        return new IdConfig(str3, enumC12182h3M19838c, arrayList, arrayList2, enumC3881eM19839a);
    }
}
