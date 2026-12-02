package tn;

import android.graphics.Rect;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.common.InputImage;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.Date;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sn.ExtractedTexts;
import sn.InterfaceC11041l0;

/* JADX INFO: renamed from: tn.o */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR0\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0018"}, m29992d2 = {"Ltn/o;", "Ltn/e;", "<init>", "()V", "Lsn/l0;", "image", "Landroid/graphics/Rect;", "viewfinderRect", "Lzt/n;", "Ltn/a;", "a", "(Lsn/l0;Landroid/graphics/Rect;Leu/b;)Ljava/lang/Object;", "Ltn/n;", "b", "()Ltn/n;", "Ltn/n;", "textEntityExtractor", "Ljava/util/HashMap;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "previousReadings", "c", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11422o implements InterfaceC11412e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC11421n textEntityExtractor = m44599b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, Integer> previousReadings = new HashMap<>();

    /* JADX INFO: renamed from: tn.o$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.analyzers.TextExtractionAnalyzer", m26366f = "TextExtractionAnalyzer.kt", m26367l = {26}, m26368m = "analyze-0E7RQCE")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42017t;

        /* JADX INFO: renamed from: u */
        public Object f42018u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42019v;

        /* JADX INFO: renamed from: x */
        public int f42021x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42019v = obj;
            this.f42021x |= Integer.MIN_VALUE;
            Object objMo44580a = C11422o.this.mo44580a(null, null, this);
            return objMo44580a == C5447c.m24843e() ? objMo44580a : C13946n.m52690a(objMo44580a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102  */
    /* JADX WARN: Code duplicated, block: B:61:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // tn.InterfaceC11412e
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo44580a(@NotNull InterfaceC11041l0 interfaceC11041l0, @Nullable Rect rect, @NotNull InterfaceC4681b<? super C13946n<? extends AbstractC11408a>> interfaceC4681b) {
        b bVar;
        C13946n c13946n;
        AbstractC11408a abstractC11408a;
        boolean z10;
        Date expirationDate;
        boolean z11;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        Object value;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f42021x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f42021x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM44598b = bVar.f42019v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f42021x;
        Date dateOfBirth = null;
        if (i11 == 0) {
            C13947o.m52701b(objM44598b);
            InterfaceC11421n interfaceC11421n = this.textEntityExtractor;
            if (interfaceC11421n != null) {
                InputImage inputImageMo43488c = interfaceC11041l0.mo43488c();
                bVar.f42017t = C6015l.m26378a(interfaceC11041l0);
                bVar.f42018u = C6015l.m26378a(rect);
                bVar.f42021x = 1;
                objM44598b = interfaceC11421n.m44598b(inputImageMo43488c, bVar);
                if (objM44598b == objM24843e) {
                    return objM24843e;
                }
            } else {
                c13946n = null;
            }
            if (c13946n != null) {
                value = c13946n.getValue();
                if (C13946n.m52696g(value)) {
                    value = null;
                }
                abstractC11408a = (AbstractC11408a) value;
            } else {
                abstractC11408a = null;
            }
            z10 = abstractC11408a instanceof AbstractC11408a.f;
            if (z10) {
                AbstractC11408a.f fVar = (AbstractC11408a.f) abstractC11408a;
                dateOfBirth = fVar.getExtractedTexts().getDateOfBirth();
                expirationDate = fVar.getExtractedTexts().getExpirationDate();
            } else {
                expirationDate = null;
            }
            if (dateOfBirth != null && expirationDate != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(dateOfBirth);
                sb2.append(expirationDate);
                String string = sb2.toString();
                HashMap<String, Integer> map = this.previousReadings;
                num2 = map.get(string);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                map.put(string, C6005b.m26363c(iIntValue2 + 1));
            }
            if (dateOfBirth != null || expirationDate == null) {
                z11 = false;
            } else {
                z11 = true;
            }
            HashMap<String, Integer> map2 = this.previousReadings;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(dateOfBirth);
            sb3.append(expirationDate);
            num = map2.get(sb3.toString());
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            boolean z12 = iIntValue >= 3;
            if (z11 || !z12) {
                if (z10) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    return C13946n.m52691b(AbstractC11408a.b.f41985a);
                }
                if (c13946n != null) {
                    return c13946n.getValue();
                }
                C13946n.Companion companion2 = C13946n.INSTANCE;
                return C13946n.m52691b(AbstractC11408a.b.f41985a);
            }
            InterfaceC11421n interfaceC11421n2 = this.textEntityExtractor;
            if (interfaceC11421n2 != null) {
                interfaceC11421n2.close();
            }
            C13946n.Companion companion3 = C13946n.INSTANCE;
            Intrinsics.checkNotNull(dateOfBirth);
            Intrinsics.checkNotNull(expirationDate);
            return C13946n.m52691b(new AbstractC11408a.f(new ExtractedTexts(dateOfBirth, expirationDate)));
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C13947o.m52701b(objM44598b);
        c13946n = (C13946n) objM44598b;
        if (c13946n != null) {
            value = c13946n.getValue();
            if (C13946n.m52696g(value)) {
                value = null;
            }
            abstractC11408a = (AbstractC11408a) value;
        } else {
            abstractC11408a = null;
        }
        z10 = abstractC11408a instanceof AbstractC11408a.f;
        if (z10) {
            AbstractC11408a.f fVar2 = (AbstractC11408a.f) abstractC11408a;
            dateOfBirth = fVar2.getExtractedTexts().getDateOfBirth();
            expirationDate = fVar2.getExtractedTexts().getExpirationDate();
        } else {
            expirationDate = null;
        }
        if (dateOfBirth != null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(dateOfBirth);
            sb4.append(expirationDate);
            String string2 = sb4.toString();
            HashMap<String, Integer> map3 = this.previousReadings;
            num2 = map3.get(string2);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            map3.put(string2, C6005b.m26363c(iIntValue2 + 1));
        }
        if (dateOfBirth != null) {
            z11 = false;
        } else {
            z11 = false;
        }
        HashMap<String, Integer> map4 = this.previousReadings;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(dateOfBirth);
        sb5.append(expirationDate);
        num = map4.get(sb5.toString());
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue >= 3) {
        }
        if (z11) {
        }
        if (z10) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            return C13946n.m52691b(AbstractC11408a.b.f41985a);
        }
        if (c13946n != null) {
            return c13946n.getValue();
        }
        C13946n.Companion companion5 = C13946n.INSTANCE;
        return C13946n.m52691b(AbstractC11408a.b.f41985a);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC11421n m44599b() throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = Class.forName("com.withpersona.sdk2.inquiry.extraction.impl.TextEntityExtractorImpl").newInstance();
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type com.withpersona.sdk2.camera.analyzers.TextEntityExtractor");
            return (InterfaceC11421n) objNewInstance;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
