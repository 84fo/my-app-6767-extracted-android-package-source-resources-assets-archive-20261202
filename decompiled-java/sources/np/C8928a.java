package np;

import android.os.Parcel;
import ar.InterfaceC0930f;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.p056ui.network.C3427a;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import gs.UiStepData;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mq.AbstractC8181b0;
import no.AbstractC8838e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081dp.C3880d;
import p084ds.AbstractC3902g;
import p084ds.CollectedData;
import p084ds.CollectedGovernmentIdDetails;
import p084ds.DocumentFile;
import p084ds.GovernmentIdCapture;
import p084ds.SelfieCapture;
import p366po.DocumentStepData;
import p396qq.SelfieStepData;
import p509vo.Frame;
import p509vo.GovernmentIdDetails;
import p509vo.InterfaceC12208n;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0005*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0005*\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\u0005*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m29992d2 = {BuildConfig.FLAVOR, "Lar/f;", "Lds/a;", "d", "(Ljava/util/List;)Lds/a;", "Lds/g;", "h", "(Lar/f;)Lds/g;", "Lpo/d;", "e", "(Lpo/d;)Lds/g;", "Ldp/d;", "f", "(Ldp/d;)Lds/g;", "Lvo/r;", "Lds/b;", "a", "(Ljava/util/List;)Lds/b;", "Lvo/n;", "Lds/e;", "b", "(Lvo/n;)Lds/e;", "Lqq/b;", "g", "(Lqq/b;)Lds/g;", "Lmq/b0;", "Lds/f;", "c", "(Lmq/b0;)Lds/f;", "Lgs/d;", "i", "(Lgs/d;)Lds/g;", "inquiry-internal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8928a {

    /* JADX INFO: renamed from: np.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34058a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f34059b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f34060c;

        static {
            int[] iArr = new int[InterfaceC12208n.d.values().length];
            try {
                iArr[InterfaceC12208n.d.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC12208n.d.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC12208n.d.FRONT_AND_BACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34058a = iArr;
            int[] iArr2 = new int[InterfaceC12208n.a.values().length];
            try {
                iArr2[InterfaceC12208n.a.f44737a.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InterfaceC12208n.a.f44738b.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC12208n.a.f44739c.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f34059b = iArr2;
            int[] iArr3 = new int[AbstractC8181b0.a.values().length];
            try {
                iArr3[AbstractC8181b0.a.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[AbstractC8181b0.a.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f34060c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final CollectedGovernmentIdDetails m36607a(List<GovernmentIdDetails> list) {
        Iterator<GovernmentIdDetails> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return new CollectedGovernmentIdDetails(null, null);
            }
            GovernmentIdDetails next = it.next();
            if ((next != null ? next.getDateOfBirth() : null) != null && next.getExpirationDate() != null) {
                return new CollectedGovernmentIdDetails(next.getDateOfBirth(), next.getExpirationDate());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final GovernmentIdCapture m36608b(InterfaceC12208n interfaceC12208n) {
        GovernmentIdCapture.d dVar;
        GovernmentIdCapture.a aVar;
        String idClassKey = interfaceC12208n.getIdClassKey();
        int i10 = a.f34058a[interfaceC12208n.getSide().ordinal()];
        if (i10 == 1) {
            dVar = GovernmentIdCapture.d.Front;
        } else if (i10 == 2) {
            dVar = GovernmentIdCapture.d.Back;
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            dVar = GovernmentIdCapture.d.FrontAndBack;
        }
        int i11 = a.f34059b[interfaceC12208n.getCaptureMethod().ordinal()];
        if (i11 == 1) {
            aVar = GovernmentIdCapture.a.Auto;
        } else if (i11 == 2) {
            aVar = GovernmentIdCapture.a.Manual;
        } else {
            if (i11 != 3) {
                throw new C13944l();
            }
            aVar = GovernmentIdCapture.a.Upload;
        }
        List<Frame> listMo47337j3 = interfaceC12208n.mo47337j3();
        ArrayList arrayList = new ArrayList();
        for (Frame frame : listMo47337j3) {
            File file = new File(frame.getAbsoluteFilePath());
            GovernmentIdCapture.Frame frame2 = file.exists() ? new GovernmentIdCapture.Frame(file, frame.getMimeType()) : null;
            if (frame2 != null) {
                arrayList.add(frame2);
            }
        }
        return new GovernmentIdCapture(idClassKey, dVar, aVar, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static final SelfieCapture m36609c(AbstractC8181b0 abstractC8181b0) {
        SelfieCapture.a aVar;
        if (!new File(abstractC8181b0.getAbsoluteFilePath()).exists()) {
            return null;
        }
        int i10 = a.f34060c[abstractC8181b0.getCaptureMethod().ordinal()];
        if (i10 == 1) {
            aVar = SelfieCapture.a.Auto;
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            aVar = SelfieCapture.a.Manual;
        }
        return new SelfieCapture(aVar, new File(abstractC8181b0.getAbsoluteFilePath()));
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final CollectedData m36610d(@NotNull List<? extends InterfaceC0930f> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC3902g abstractC3902gM36614h = m36614h((InterfaceC0930f) it.next());
            if (abstractC3902gM36614h != null) {
                arrayList.add(abstractC3902gM36614h);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new CollectedData(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC3902g m36611e(DocumentStepData documentStepData) {
        DocumentFile documentFile;
        String stepName = documentStepData.getStepName();
        List<AbstractC8838e> listM40271a = documentStepData.m40271a();
        ArrayList arrayList = new ArrayList();
        for (AbstractC8838e abstractC8838e : listM40271a) {
            if (abstractC8838e instanceof AbstractC8838e.Local) {
                documentFile = new DocumentFile(new File(((AbstractC8838e.Local) abstractC8838e).getAbsoluteFilePath()));
            } else {
                if (!(abstractC8838e instanceof AbstractC8838e.Remote)) {
                    throw new C13944l();
                }
                String absoluteFilePath = ((AbstractC8838e.Remote) abstractC8838e).getAbsoluteFilePath();
                documentFile = absoluteFilePath != null ? new DocumentFile(new File(absoluteFilePath)) : null;
            }
            if (documentFile != null) {
                arrayList.add(documentFile);
            }
        }
        return new AbstractC3902g.DocumentStepData(stepName, arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC3902g m36612f(C3880d c3880d) {
        String stepName = c3880d.getStepName();
        List<InterfaceC12208n> listM19832a = c3880d.m19832a();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM19832a, 10));
        Iterator<T> it = listM19832a.iterator();
        while (it.hasNext()) {
            arrayList.add(m36608b((InterfaceC12208n) it.next()));
        }
        List<InterfaceC12208n> listM19832a2 = c3880d.m19832a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM19832a2) {
            if (obj instanceof InterfaceC12208n.GovernmentIdImage) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(C7222q.m30228u(arrayList2, 10));
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            arrayList3.add(((InterfaceC12208n.GovernmentIdImage) obj2).getIdDetails());
        }
        return new AbstractC3902g.GovernmentIdStepData(stepName, arrayList, m36607a(arrayList3));
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC3902g m36613g(SelfieStepData selfieStepData) {
        String stepName = selfieStepData.getStepName();
        AbstractC8181b0 centerCapture = selfieStepData.getCenterCapture();
        SelfieCapture selfieCaptureM36609c = centerCapture != null ? m36609c(centerCapture) : null;
        AbstractC8181b0 centerCapture2 = selfieStepData.getCenterCapture();
        SelfieCapture selfieCaptureM36609c2 = centerCapture2 != null ? m36609c(centerCapture2) : null;
        AbstractC8181b0 centerCapture3 = selfieStepData.getCenterCapture();
        return new AbstractC3902g.SelfieStepData(stepName, selfieCaptureM36609c, selfieCaptureM36609c2, centerCapture3 != null ? m36609c(centerCapture3) : null);
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public static final AbstractC3902g m36614h(@NotNull InterfaceC0930f interfaceC0930f) {
        Intrinsics.checkNotNullParameter(interfaceC0930f, "<this>");
        if (interfaceC0930f instanceof UiStepData) {
            return m36615i((UiStepData) interfaceC0930f);
        }
        if (interfaceC0930f instanceof SelfieStepData) {
            return m36613g((SelfieStepData) interfaceC0930f);
        }
        if (interfaceC0930f instanceof C3880d) {
            return m36612f((C3880d) interfaceC0930f);
        }
        if (interfaceC0930f instanceof DocumentStepData) {
            return m36611e((DocumentStepData) interfaceC0930f);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final AbstractC3902g m36615i(@NotNull UiStepData uiStepData) {
        Intrinsics.checkNotNullParameter(uiStepData, "<this>");
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = uiStepData.m26351a().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            try {
                Object objM18247a = C3427a.m18247a((ComponentParam) entry.getValue());
                parcelObtain.writeValue(objM18247a);
                linkedHashMap.put(str, objM18247a);
            } catch (RuntimeException unused) {
            }
        }
        parcelObtain.recycle();
        return new AbstractC3902g.UiStepData(uiStepData.getStepName(), linkedHashMap);
    }
}
