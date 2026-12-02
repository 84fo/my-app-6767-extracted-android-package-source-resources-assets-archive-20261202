package es;

import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputFileUploadComponent;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.InterfaceC10381d;
import p397qr.InterfaceC10418i;
import p397qr.InterfaceC10529x5;
import p397qr.InterfaceC10536y5;
import p397qr.SubmitButtonComponent;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: es.m1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Les/i4$a;", BuildConfig.FLAVOR, "componentName", "b", "(Les/i4$a;Ljava/lang/String;)Les/i4$a;", BuildConfig.FLAVOR, "Lqr/x5;", "d", "(Ljava/util/List;)Ljava/util/List;", "ui_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4567m1 {

    /* JADX INFO: renamed from: es.m1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Function1<SubmitButtonComponent, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f18462a = new a();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SubmitButtonComponent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final AbstractC4538i4.Displaying m21990b(@NotNull AbstractC4538i4.Displaying displaying, @Nullable final String str) {
        InterfaceC10381d interfaceC10381d;
        Intrinsics.checkNotNullParameter(displaying, "<this>");
        if (str == null || str.length() == 0) {
            interfaceC10381d = (SubmitButtonComponent) C11100h.m43712a(displaying.getComponents(), C7252d0.m30323b(SubmitButtonComponent.class), a.f18462a);
            if (interfaceC10381d == null) {
                return displaying;
            }
        } else {
            interfaceC10381d = (InterfaceC10418i) C11100h.m43712a(displaying.getComponents(), C7252d0.m30323b(InterfaceC10418i.class), new Function1() { // from class: es.l1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C4567m1.m21991c(str, (InterfaceC10418i) obj));
                }
            });
            if (interfaceC10381d == null) {
                return displaying;
            }
        }
        return AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(interfaceC10381d, 0, null), null, false, false, null, null, null, false, 0, null, 0, 261919, null);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m21991c(String str, InterfaceC10418i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @NotNull
    /* JADX INFO: renamed from: d */
    public static final List<InterfaceC10529x5> m21992d(@NotNull List<? extends InterfaceC10529x5> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelableMo17822s1 : list) {
            if (parcelableMo17822s1 instanceof InputFileUploadComponent) {
                parcelableMo17822s1 = null;
            } else if (parcelableMo17822s1 instanceof InterfaceC10536y5) {
                InterfaceC10536y5 interfaceC10536y5 = (InterfaceC10536y5) parcelableMo17822s1;
                List<InterfaceC10529x5> listM21992d = m21992d(interfaceC10536y5.getChildren());
                if (listM21992d.isEmpty()) {
                    parcelableMo17822s1 = null;
                } else {
                    parcelableMo17822s1 = interfaceC10536y5.mo17822s1(listM21992d);
                }
            }
            if (parcelableMo17822s1 != null) {
                arrayList.add(parcelableMo17822s1);
            }
        }
        return arrayList;
    }
}
