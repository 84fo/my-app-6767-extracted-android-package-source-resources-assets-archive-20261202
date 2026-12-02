package p509vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ls.AbstractC7682c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p057cp.InterfaceC3433d;
import p081dp.GovernmentIdRequestArguments;
import p201ip.EnumC6648x;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11060v;

/* JADX INFO: renamed from: vo.j0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u000e()*+,-./0123\f4B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0004R\"\u0010\u0012\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138 X \u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178 X \u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178 X \u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\u00008 X \u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010'\u001a\u0004\u0018\u00010\u00058 X \u0004¢\u0006\u0006\u001a\u0004\b%\u0010&\u0082\u0001\f56789:;<=>?@¨\u0006A"}, m29992d2 = {"Lvo/j0;", "Lls/c;", "Landroid/os/Parcelable;", "<init>", "()V", BuildConfig.FLAVOR, "error", "u", "(Ljava/lang/String;)Lvo/j0;", BuildConfig.FLAVOR, "v", BuildConfig.FLAVOR, "a", "Z", "z", "()Z", "F", "(Z)V", "didGoBack", "Lvo/i3;", "y", "()Lvo/i3;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "D", "()Ljava/util/List;", "uploadingIds", "C", "parts", BuildConfig.FLAVOR, "B", "()I", "partIndex", "w", "()Lvo/j0;", "backState", "x", "()Ljava/lang/String;", "countryCode", "h", "l", "c", "n", "d", "j", "i", "k", "e", "f", "g", "m", "b", "Lvo/j0$a;", "Lvo/j0$b;", "Lvo/j0$c;", "Lvo/j0$d;", "Lvo/j0$e;", "Lvo/j0$f;", "Lvo/j0$g;", "Lvo/j0$h;", "Lvo/j0$j;", "Lvo/j0$l;", "Lvo/j0$m;", "Lvo/j0$n;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC12189j0 extends AbstractC7682c implements Parcelable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean didGoBack;

    /* JADX INFO: renamed from: vo.j0$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u009e\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b$\u0010\u0019J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u001a\u0010\n\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010#R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b?\u00101R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b7\u0010BR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\bC\u0010/\u001a\u0004\bD\u00101R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bE\u0010<\u001a\u0004\bF\u0010#R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bG\u0010<\u001a\u0004\bH\u0010#¨\u0006I"}, m29992d2 = {"Lvo/j0$b;", "Lvo/j0;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Lvo/m;", "captureFrames", "Lsn/v;", "cameraProperties", "Lvo/f3;", "idConfigsForCountry", "selectedCountryCode", "selectedIdClass", "<init>", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ljava/util/List;Lsn/v;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ljava/util/List;Lsn/v;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lvo/j0$b;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "J", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "I", "B", "f", "Lvo/j0;", "w", "()Lvo/j0;", "g", "Ljava/lang/String;", "x", "h", "getCaptureFrames", "i", "Lsn/v;", "()Lsn/v;", "j", "L", "k", "M", "l", "N", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class AutoClassificationManualSelect extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<AutoClassificationManualSelect> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Frame> captureFrames;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<IdConfigForCountry> idConfigsForCountry;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String selectedCountryCode;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final String selectedIdClass;

        /* JADX INFO: renamed from: vo.j0$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<AutoClassificationManualSelect> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutoClassificationManualSelect createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(AutoClassificationManualSelect.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(AutoClassificationManualSelect.class.getClassLoader()));
                }
                int i14 = parcel.readInt();
                AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) parcel.readParcelable(AutoClassificationManualSelect.class.getClassLoader());
                String string = parcel.readString();
                int i15 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(Frame.CREATOR.createFromParcel(parcel));
                }
                C11060v c11060v = (C11060v) parcel.readParcelable(AutoClassificationManualSelect.class.getClassLoader());
                int i17 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList4.add(IdConfigForCountry.CREATOR.createFromParcel(parcel));
                }
                return new AutoClassificationManualSelect(sideIdPartCreateFromParcel, arrayList, arrayList2, i14, abstractC12189j0, string, arrayList3, c11060v, arrayList4, parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AutoClassificationManualSelect[] newArray(int i10) {
                return new AutoClassificationManualSelect[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AutoClassificationManualSelect(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @NotNull List<Frame> captureFrames, @NotNull C11060v cameraProperties, @NotNull List<IdConfigForCountry> idConfigsForCountry, @Nullable String str2, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureFrames, "captureFrames");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            Intrinsics.checkNotNullParameter(idConfigsForCountry, "idConfigsForCountry");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.captureFrames = captureFrames;
            this.cameraProperties = cameraProperties;
            this.idConfigsForCountry = idConfigsForCountry;
            this.selectedCountryCode = str2;
            this.selectedIdClass = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ AutoClassificationManualSelect m47223H(AutoClassificationManualSelect autoClassificationManualSelect, AbstractC12187i3.SideIdPart sideIdPart, List list, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, List list3, C11060v c11060v, List list4, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                sideIdPart = autoClassificationManualSelect.currentPart;
            }
            if ((i11 & 2) != 0) {
                list = autoClassificationManualSelect.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                list2 = autoClassificationManualSelect.parts;
            }
            if ((i11 & 8) != 0) {
                i10 = autoClassificationManualSelect.partIndex;
            }
            if ((i11 & 16) != 0) {
                abstractC12189j0 = autoClassificationManualSelect.backState;
            }
            if ((i11 & 32) != 0) {
                str = autoClassificationManualSelect.countryCode;
            }
            if ((i11 & 64) != 0) {
                list3 = autoClassificationManualSelect.captureFrames;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                c11060v = autoClassificationManualSelect.cameraProperties;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                list4 = autoClassificationManualSelect.idConfigsForCountry;
            }
            if ((i11 & Barcode.FORMAT_UPC_A) != 0) {
                str2 = autoClassificationManualSelect.selectedCountryCode;
            }
            if ((i11 & Barcode.FORMAT_UPC_E) != 0) {
                str3 = autoClassificationManualSelect.selectedIdClass;
            }
            String str4 = str2;
            String str5 = str3;
            C11060v c11060v2 = c11060v;
            List list5 = list4;
            String str6 = str;
            List list6 = list3;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            List list7 = list2;
            return autoClassificationManualSelect.m47224G(sideIdPart, list, list7, i10, abstractC12189j1, str6, list6, c11060v2, list5, str4, str5);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final AutoClassificationManualSelect m47224G(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @Nullable String countryCode, @NotNull List<Frame> captureFrames, @NotNull C11060v cameraProperties, @NotNull List<IdConfigForCountry> idConfigsForCountry, @Nullable String selectedCountryCode, @Nullable String selectedIdClass) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureFrames, "captureFrames");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            Intrinsics.checkNotNullParameter(idConfigsForCountry, "idConfigsForCountry");
            return new AutoClassificationManualSelect(currentPart, uploadingIds, parts, partIndex, backState, countryCode, captureFrames, cameraProperties, idConfigsForCountry, selectedCountryCode, selectedIdClass);
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @NotNull
        /* JADX INFO: renamed from: L */
        public final List<IdConfigForCountry> m47226L() {
            return this.idConfigsForCountry;
        }

        @Nullable
        /* JADX INFO: renamed from: M, reason: from getter */
        public final String getSelectedCountryCode() {
            return this.selectedCountryCode;
        }

        @Nullable
        /* JADX INFO: renamed from: N, reason: from getter */
        public final String getSelectedIdClass() {
            return this.selectedIdClass;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoClassificationManualSelect)) {
                return false;
            }
            AutoClassificationManualSelect autoClassificationManualSelect = (AutoClassificationManualSelect) other;
            return Intrinsics.m30301c(this.currentPart, autoClassificationManualSelect.currentPart) && Intrinsics.m30301c(this.uploadingIds, autoClassificationManualSelect.uploadingIds) && Intrinsics.m30301c(this.parts, autoClassificationManualSelect.parts) && this.partIndex == autoClassificationManualSelect.partIndex && Intrinsics.m30301c(this.backState, autoClassificationManualSelect.backState) && Intrinsics.m30301c(this.countryCode, autoClassificationManualSelect.countryCode) && Intrinsics.m30301c(this.captureFrames, autoClassificationManualSelect.captureFrames) && Intrinsics.m30301c(this.cameraProperties, autoClassificationManualSelect.cameraProperties) && Intrinsics.m30301c(this.idConfigsForCountry, autoClassificationManualSelect.idConfigsForCountry) && Intrinsics.m30301c(this.selectedCountryCode, autoClassificationManualSelect.selectedCountryCode) && Intrinsics.m30301c(this.selectedIdClass, autoClassificationManualSelect.selectedIdClass);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final C11060v getCameraProperties() {
            return this.cameraProperties;
        }

        public int hashCode() {
            int iHashCode = ((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str = this.countryCode;
            int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.captureFrames.hashCode()) * 31) + this.cameraProperties.hashCode()) * 31) + this.idConfigsForCountry.hashCode()) * 31;
            String str2 = this.selectedCountryCode;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.selectedIdClass;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AutoClassificationManualSelect(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", countryCode=" + this.countryCode + ", captureFrames=" + this.captureFrames + ", cameraProperties=" + this.cameraProperties + ", idConfigsForCountry=" + this.idConfigsForCountry + ", selectedCountryCode=" + this.selectedCountryCode + ", selectedIdClass=" + this.selectedIdClass + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            List<Frame> list3 = this.captureFrames;
            dest.writeInt(list3.size());
            Iterator<Frame> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.cameraProperties, flags);
            List<IdConfigForCountry> list4 = this.idConfigsForCountry;
            dest.writeInt(list4.size());
            Iterator<IdConfigForCountry> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.selectedCountryCode);
            dest.writeString(this.selectedIdClass);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }
    }

    /* JADX INFO: renamed from: vo.j0$d, reason: from toString */
    @Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ|\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b;\u00101R\u001a\u0010\u000e\u001a\u00020\r8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0010X\u0090\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010#R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006J"}, m29992d2 = {"Lvo/j0$d;", "Lvo/j0;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/f;", "captureConfig", "Lvo/n$b;", "idForReview", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Lcp/d;", "hint", "<init>", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/n$b;Ljava/util/List;ILvo/j0;Ljava/lang/String;Lcp/d;)V", BuildConfig.FLAVOR, "v", "()V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/n$b;Ljava/util/List;ILvo/j0;Ljava/lang/String;Lcp/d;)Lvo/j0$d;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "L", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "Lvo/f;", "J", "()Lvo/f;", "e", "Lvo/n$b;", "N", "()Lvo/n$b;", "f", "C", "g", "I", "B", "h", "Lvo/j0;", "w", "()Lvo/j0;", "i", "Ljava/lang/String;", "x", "j", "Lcp/d;", "M", "()Lcp/d;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class CountdownToCapture extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<CountdownToCapture> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12168f captureConfig;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12208n.GovernmentIdImage idForReview;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final InterfaceC3433d hint;

        /* JADX INFO: renamed from: vo.j0$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<CountdownToCapture> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CountdownToCapture createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(CountdownToCapture.class.getClassLoader()));
                }
                InterfaceC12168f interfaceC12168f = (InterfaceC12168f) parcel.readParcelable(CountdownToCapture.class.getClassLoader());
                InterfaceC12208n.GovernmentIdImage governmentIdImageCreateFromParcel = InterfaceC12208n.GovernmentIdImage.CREATOR.createFromParcel(parcel);
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(CountdownToCapture.class.getClassLoader()));
                }
                return new CountdownToCapture(sideIdPartCreateFromParcel, arrayList, interfaceC12168f, governmentIdImageCreateFromParcel, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(CountdownToCapture.class.getClassLoader()), parcel.readString(), (InterfaceC3433d) parcel.readParcelable(CountdownToCapture.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CountdownToCapture[] newArray(int i10) {
                return new CountdownToCapture[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public CountdownToCapture(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12208n.GovernmentIdImage idForReview, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @Nullable InterfaceC3433d interfaceC3433d) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(idForReview, "idForReview");
            Intrinsics.checkNotNullParameter(parts, "parts");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.captureConfig = captureConfig;
            this.idForReview = idForReview;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.hint = interfaceC3433d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ CountdownToCapture m47240H(CountdownToCapture countdownToCapture, AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12208n.GovernmentIdImage governmentIdImage, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, InterfaceC3433d interfaceC3433d, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                sideIdPart = countdownToCapture.currentPart;
            }
            if ((i11 & 2) != 0) {
                list = countdownToCapture.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                interfaceC12168f = countdownToCapture.captureConfig;
            }
            if ((i11 & 8) != 0) {
                governmentIdImage = countdownToCapture.idForReview;
            }
            if ((i11 & 16) != 0) {
                list2 = countdownToCapture.parts;
            }
            if ((i11 & 32) != 0) {
                i10 = countdownToCapture.partIndex;
            }
            if ((i11 & 64) != 0) {
                abstractC12189j0 = countdownToCapture.backState;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                str = countdownToCapture.countryCode;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                interfaceC3433d = countdownToCapture.hint;
            }
            String str2 = str;
            InterfaceC3433d interfaceC3433d2 = interfaceC3433d;
            int i12 = i10;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            List list3 = list2;
            InterfaceC12168f interfaceC12168f2 = interfaceC12168f;
            return countdownToCapture.m47241G(sideIdPart, list, interfaceC12168f2, governmentIdImage, list3, i12, abstractC12189j1, str2, interfaceC3433d2);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final CountdownToCapture m47241G(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12208n.GovernmentIdImage idForReview, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @Nullable String countryCode, @Nullable InterfaceC3433d hint) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(idForReview, "idForReview");
            Intrinsics.checkNotNullParameter(parts, "parts");
            return new CountdownToCapture(currentPart, uploadingIds, captureConfig, idForReview, parts, partIndex, backState, countryCode, hint);
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public final InterfaceC12168f getCaptureConfig() {
            return this.captureConfig;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: L, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @Nullable
        /* JADX INFO: renamed from: M, reason: from getter */
        public final InterfaceC3433d getHint() {
            return this.hint;
        }

        @NotNull
        /* JADX INFO: renamed from: N, reason: from getter */
        public final InterfaceC12208n.GovernmentIdImage getIdForReview() {
            return this.idForReview;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CountdownToCapture)) {
                return false;
            }
            CountdownToCapture countdownToCapture = (CountdownToCapture) other;
            return Intrinsics.m30301c(this.currentPart, countdownToCapture.currentPart) && Intrinsics.m30301c(this.uploadingIds, countdownToCapture.uploadingIds) && Intrinsics.m30301c(this.captureConfig, countdownToCapture.captureConfig) && Intrinsics.m30301c(this.idForReview, countdownToCapture.idForReview) && Intrinsics.m30301c(this.parts, countdownToCapture.parts) && this.partIndex == countdownToCapture.partIndex && Intrinsics.m30301c(this.backState, countdownToCapture.backState) && Intrinsics.m30301c(this.countryCode, countdownToCapture.countryCode) && Intrinsics.m30301c(this.hint, countdownToCapture.hint);
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.captureConfig.hashCode()) * 31) + this.idForReview.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str = this.countryCode;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            InterfaceC3433d interfaceC3433d = this.hint;
            return iHashCode3 + (interfaceC3433d != null ? interfaceC3433d.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CountdownToCapture(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", captureConfig=" + this.captureConfig + ", idForReview=" + this.idForReview + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", countryCode=" + this.countryCode + ", hint=" + this.hint + ")";
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: v */
        public void mo47212v() {
            super.mo47212v();
            Iterator<T> it = this.idForReview.mo47337j3().iterator();
            while (it.hasNext()) {
                new File(((Frame) it.next()).getAbsoluteFilePath()).delete();
            }
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            dest.writeParcelable(this.captureConfig, flags);
            this.idForReview.writeToParcel(dest, flags);
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            dest.writeParcelable(this.hint, flags);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }
    }

    /* JADX INFO: renamed from: vo.j0$e, reason: from toString */
    @Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0086\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u001a\u0010&\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\b\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R\u001a\u0010\u000b\u001a\u00020\n8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bD\u0010*\u001a\u0004\bE\u0010FR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006K"}, m29992d2 = {"Lvo/j0$e;", "Lvo/j0;", "Lvo/d3;", "id", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/i3;", "currentPart", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Ldp/c;", "governmentIdRequestArguments", BuildConfig.FLAVOR, "minDurationMs", BuildConfig.FLAVOR, "isDelayComplete", "<init>", "(Lvo/d3;Ljava/util/List;Lvo/i3;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ldp/c;JZ)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/d3;Ljava/util/List;Lvo/i3;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ldp/c;JZ)Lvo/j0$e;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/d3;", "J", "()Lvo/d3;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "Lvo/i3;", "y", "()Lvo/i3;", "e", "C", "f", "I", "B", "g", "Lvo/j0;", "w", "()Lvo/j0;", "h", "Ljava/lang/String;", "x", "i", "Ldp/c;", "getGovernmentIdRequestArguments", "()Ldp/c;", "j", "L", "()J", "k", "Z", "M", "()Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class FinalizeLocalVideoCapture extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<FinalizeLocalVideoCapture> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdConfig id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3 currentPart;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final GovernmentIdRequestArguments governmentIdRequestArguments;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final long minDurationMs;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean isDelayComplete;

        /* JADX INFO: renamed from: vo.j0$e$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<FinalizeLocalVideoCapture> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FinalizeLocalVideoCapture createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                IdConfig idConfigCreateFromParcel = IdConfig.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(FinalizeLocalVideoCapture.class.getClassLoader()));
                }
                AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) parcel.readParcelable(FinalizeLocalVideoCapture.class.getClassLoader());
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(FinalizeLocalVideoCapture.class.getClassLoader()));
                }
                return new FinalizeLocalVideoCapture(idConfigCreateFromParcel, arrayList, abstractC12187i3, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(FinalizeLocalVideoCapture.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : GovernmentIdRequestArguments.CREATOR.createFromParcel(parcel), parcel.readLong(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FinalizeLocalVideoCapture[] newArray(int i10) {
                return new FinalizeLocalVideoCapture[i10];
            }
        }

        public /* synthetic */ FinalizeLocalVideoCapture(IdConfig idConfig, List list, AbstractC12187i3 abstractC12187i3, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, GovernmentIdRequestArguments governmentIdRequestArguments, long j10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(idConfig, list, abstractC12187i3, list2, i10, (i11 & 32) != 0 ? null : abstractC12189j0, str, (i11 & Barcode.FORMAT_ITF) != 0 ? null : governmentIdRequestArguments, (i11 & Barcode.FORMAT_QR_CODE) != 0 ? 3000L : j10, (i11 & Barcode.FORMAT_UPC_A) != 0 ? false : z10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ FinalizeLocalVideoCapture m47248H(FinalizeLocalVideoCapture finalizeLocalVideoCapture, IdConfig idConfig, List list, AbstractC12187i3 abstractC12187i3, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, GovernmentIdRequestArguments governmentIdRequestArguments, long j10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                idConfig = finalizeLocalVideoCapture.id;
            }
            if ((i11 & 2) != 0) {
                list = finalizeLocalVideoCapture.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                abstractC12187i3 = finalizeLocalVideoCapture.currentPart;
            }
            if ((i11 & 8) != 0) {
                list2 = finalizeLocalVideoCapture.parts;
            }
            if ((i11 & 16) != 0) {
                i10 = finalizeLocalVideoCapture.partIndex;
            }
            if ((i11 & 32) != 0) {
                abstractC12189j0 = finalizeLocalVideoCapture.backState;
            }
            if ((i11 & 64) != 0) {
                str = finalizeLocalVideoCapture.countryCode;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                governmentIdRequestArguments = finalizeLocalVideoCapture.governmentIdRequestArguments;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                j10 = finalizeLocalVideoCapture.minDurationMs;
            }
            if ((i11 & Barcode.FORMAT_UPC_A) != 0) {
                z10 = finalizeLocalVideoCapture.isDelayComplete;
            }
            boolean z11 = z10;
            long j11 = j10;
            String str2 = str;
            GovernmentIdRequestArguments governmentIdRequestArguments2 = governmentIdRequestArguments;
            int i12 = i10;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            return finalizeLocalVideoCapture.m47249G(idConfig, list, abstractC12187i3, list2, i12, abstractC12189j1, str2, governmentIdRequestArguments2, j11, z11);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final FinalizeLocalVideoCapture m47249G(@NotNull IdConfig id2, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull AbstractC12187i3 currentPart, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @Nullable String countryCode, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, long minDurationMs, boolean isDelayComplete) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(parts, "parts");
            return new FinalizeLocalVideoCapture(id2, uploadingIds, currentPart, parts, partIndex, backState, countryCode, governmentIdRequestArguments, minDurationMs, isDelayComplete);
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public final IdConfig getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final long getMinDurationMs() {
            return this.minDurationMs;
        }

        /* JADX INFO: renamed from: M, reason: from getter */
        public final boolean getIsDelayComplete() {
            return this.isDelayComplete;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinalizeLocalVideoCapture)) {
                return false;
            }
            FinalizeLocalVideoCapture finalizeLocalVideoCapture = (FinalizeLocalVideoCapture) other;
            return Intrinsics.m30301c(this.id, finalizeLocalVideoCapture.id) && Intrinsics.m30301c(this.uploadingIds, finalizeLocalVideoCapture.uploadingIds) && Intrinsics.m30301c(this.currentPart, finalizeLocalVideoCapture.currentPart) && Intrinsics.m30301c(this.parts, finalizeLocalVideoCapture.parts) && this.partIndex == finalizeLocalVideoCapture.partIndex && Intrinsics.m30301c(this.backState, finalizeLocalVideoCapture.backState) && Intrinsics.m30301c(this.countryCode, finalizeLocalVideoCapture.countryCode) && Intrinsics.m30301c(this.governmentIdRequestArguments, finalizeLocalVideoCapture.governmentIdRequestArguments) && this.minDurationMs == finalizeLocalVideoCapture.minDurationMs && this.isDelayComplete == finalizeLocalVideoCapture.isDelayComplete;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.id.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.currentPart.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str = this.countryCode;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            GovernmentIdRequestArguments governmentIdRequestArguments = this.governmentIdRequestArguments;
            return ((((iHashCode3 + (governmentIdRequestArguments != null ? governmentIdRequestArguments.hashCode() : 0)) * 31) + Long.hashCode(this.minDurationMs)) * 31) + Boolean.hashCode(this.isDelayComplete);
        }

        @NotNull
        public String toString() {
            return "FinalizeLocalVideoCapture(id=" + this.id + ", uploadingIds=" + this.uploadingIds + ", currentPart=" + this.currentPart + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", countryCode=" + this.countryCode + ", governmentIdRequestArguments=" + this.governmentIdRequestArguments + ", minDurationMs=" + this.minDurationMs + ", isDelayComplete=" + this.isDelayComplete + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.id.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            dest.writeParcelable(this.currentPart, flags);
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            GovernmentIdRequestArguments governmentIdRequestArguments = this.governmentIdRequestArguments;
            if (governmentIdRequestArguments == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                governmentIdRequestArguments.writeToParcel(dest, flags);
            }
            dest.writeLong(this.minDurationMs);
            dest.writeInt(this.isDelayComplete ? 1 : 0);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: y, reason: from getter */
        public AbstractC12187i3 getCurrentPart() {
            return this.currentPart;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FinalizeLocalVideoCapture(@NotNull IdConfig id2, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull AbstractC12187i3 currentPart, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, long j10, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(parts, "parts");
            this.id = id2;
            this.uploadingIds = uploadingIds;
            this.currentPart = currentPart;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.governmentIdRequestArguments = governmentIdRequestArguments;
            this.minDurationMs = j10;
            this.isDelayComplete = z10;
        }
    }

    /* JADX INFO: renamed from: vo.j0$f */
    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b(\u00106¨\u00067"}, m29992d2 = {"Lvo/j0$f;", "Lvo/j0;", "Lvo/i3;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Lvo/d3;", "id", "Lsn/v;", "cameraProperties", "<init>", "(Lvo/i3;Ljava/util/List;Ljava/util/List;ILvo/j0;Ljava/lang/String;Lvo/d3;Lsn/v;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Lvo/i3;", "y", "()Lvo/i3;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "I", "B", "f", "Lvo/j0;", "w", "()Lvo/j0;", "g", "Ljava/lang/String;", "x", "()Ljava/lang/String;", "h", "Lvo/d3;", "G", "()Lvo/d3;", "i", "Lsn/v;", "()Lsn/v;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC12187i3 currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int partIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final IdConfig id;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: vo.j0$f$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<f> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final f createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) parcel.readParcelable(f.class.getClassLoader());
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(f.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(f.class.getClassLoader()));
                }
                return new f(abstractC12187i3, arrayList, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(f.class.getClassLoader()), parcel.readString(), IdConfig.CREATOR.createFromParcel(parcel), (C11060v) parcel.readParcelable(f.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final f[] newArray(int i10) {
                return new f[i10];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(@NotNull AbstractC12187i3 currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @NotNull IdConfig id2, @NotNull C11060v cameraProperties) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.id = id2;
            this.cameraProperties = cameraProperties;
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G, reason: from getter */
        public final IdConfig getId() {
            return this.id;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final C11060v getCameraProperties() {
            return this.cameraProperties;
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.currentPart, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            this.id.writeToParcel(dest, flags);
            dest.writeParcelable(this.cameraProperties, flags);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: y, reason: from getter */
        public AbstractC12187i3 getCurrentPart() {
            return this.currentPart;
        }
    }

    /* JADX INFO: renamed from: vo.j0$g, reason: from toString */
    @Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\u008e\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010\u001dJ\u001a\u0010*\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u001a\u0010\n\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010&R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b9\u0010FR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bH\u0010\u001dR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006Q"}, m29992d2 = {"Lvo/j0$g;", "Lvo/j0;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Lvo/f;", "captureConfig", "Lsn/v;", "cameraProperties", "torchDurationMs", "Lvo/n$b;", "capturedImage", BuildConfig.FLAVOR, "holographicTorchEnabled", "<init>", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILvo/j0;Ljava/lang/String;Lvo/f;Lsn/v;ILvo/n$b;Z)V", BuildConfig.FLAVOR, "v", "()V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILvo/j0;Ljava/lang/String;Lvo/f;Lsn/v;ILvo/n$b;Z)Lvo/j0$g;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "M", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "I", "B", "f", "Lvo/j0;", "w", "()Lvo/j0;", "g", "Ljava/lang/String;", "x", "h", "Lvo/f;", "J", "()Lvo/f;", "i", "Lsn/v;", "()Lsn/v;", "j", "O", "k", "Lvo/n$b;", "L", "()Lvo/n$b;", "l", "Z", "N", "()Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class HolographicTorchDelay extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<HolographicTorchDelay> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12168f captureConfig;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final int torchDurationMs;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12208n.GovernmentIdImage capturedImage;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean holographicTorchEnabled;

        /* JADX INFO: renamed from: vo.j0$g$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<HolographicTorchDelay> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HolographicTorchDelay createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(HolographicTorchDelay.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(HolographicTorchDelay.class.getClassLoader()));
                }
                return new HolographicTorchDelay(sideIdPartCreateFromParcel, arrayList, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(HolographicTorchDelay.class.getClassLoader()), parcel.readString(), (InterfaceC12168f) parcel.readParcelable(HolographicTorchDelay.class.getClassLoader()), (C11060v) parcel.readParcelable(HolographicTorchDelay.class.getClassLoader()), parcel.readInt(), InterfaceC12208n.GovernmentIdImage.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HolographicTorchDelay[] newArray(int i10) {
                return new HolographicTorchDelay[i10];
            }
        }

        public /* synthetic */ HolographicTorchDelay(AbstractC12187i3.SideIdPart sideIdPart, List list, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, InterfaceC12168f interfaceC12168f, C11060v c11060v, int i11, InterfaceC12208n.GovernmentIdImage governmentIdImage, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(sideIdPart, list, list2, i10, abstractC12189j0, str, interfaceC12168f, c11060v, i11, governmentIdImage, (i12 & Barcode.FORMAT_UPC_E) != 0 ? true : z10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ HolographicTorchDelay m47259H(HolographicTorchDelay holographicTorchDelay, AbstractC12187i3.SideIdPart sideIdPart, List list, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, InterfaceC12168f interfaceC12168f, C11060v c11060v, int i11, InterfaceC12208n.GovernmentIdImage governmentIdImage, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                sideIdPart = holographicTorchDelay.currentPart;
            }
            if ((i12 & 2) != 0) {
                list = holographicTorchDelay.uploadingIds;
            }
            if ((i12 & 4) != 0) {
                list2 = holographicTorchDelay.parts;
            }
            if ((i12 & 8) != 0) {
                i10 = holographicTorchDelay.partIndex;
            }
            if ((i12 & 16) != 0) {
                abstractC12189j0 = holographicTorchDelay.backState;
            }
            if ((i12 & 32) != 0) {
                str = holographicTorchDelay.countryCode;
            }
            if ((i12 & 64) != 0) {
                interfaceC12168f = holographicTorchDelay.captureConfig;
            }
            if ((i12 & Barcode.FORMAT_ITF) != 0) {
                c11060v = holographicTorchDelay.cameraProperties;
            }
            if ((i12 & Barcode.FORMAT_QR_CODE) != 0) {
                i11 = holographicTorchDelay.torchDurationMs;
            }
            if ((i12 & Barcode.FORMAT_UPC_A) != 0) {
                governmentIdImage = holographicTorchDelay.capturedImage;
            }
            if ((i12 & Barcode.FORMAT_UPC_E) != 0) {
                z10 = holographicTorchDelay.holographicTorchEnabled;
            }
            InterfaceC12208n.GovernmentIdImage governmentIdImage2 = governmentIdImage;
            boolean z11 = z10;
            C11060v c11060v2 = c11060v;
            int i13 = i11;
            String str2 = str;
            InterfaceC12168f interfaceC12168f2 = interfaceC12168f;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            List list3 = list2;
            return holographicTorchDelay.m47260G(sideIdPart, list, list3, i10, abstractC12189j1, str2, interfaceC12168f2, c11060v2, i13, governmentIdImage2, z11);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final HolographicTorchDelay m47260G(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @Nullable String countryCode, @NotNull InterfaceC12168f captureConfig, @NotNull C11060v cameraProperties, int torchDurationMs, @NotNull InterfaceC12208n.GovernmentIdImage capturedImage, boolean holographicTorchEnabled) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            Intrinsics.checkNotNullParameter(capturedImage, "capturedImage");
            return new HolographicTorchDelay(currentPart, uploadingIds, parts, partIndex, backState, countryCode, captureConfig, cameraProperties, torchDurationMs, capturedImage, holographicTorchEnabled);
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public final InterfaceC12168f getCaptureConfig() {
            return this.captureConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: L, reason: from getter */
        public final InterfaceC12208n.GovernmentIdImage getCapturedImage() {
            return this.capturedImage;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: M, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        /* JADX INFO: renamed from: N, reason: from getter */
        public final boolean getHolographicTorchEnabled() {
            return this.holographicTorchEnabled;
        }

        /* JADX INFO: renamed from: O, reason: from getter */
        public final int getTorchDurationMs() {
            return this.torchDurationMs;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HolographicTorchDelay)) {
                return false;
            }
            HolographicTorchDelay holographicTorchDelay = (HolographicTorchDelay) other;
            return Intrinsics.m30301c(this.currentPart, holographicTorchDelay.currentPart) && Intrinsics.m30301c(this.uploadingIds, holographicTorchDelay.uploadingIds) && Intrinsics.m30301c(this.parts, holographicTorchDelay.parts) && this.partIndex == holographicTorchDelay.partIndex && Intrinsics.m30301c(this.backState, holographicTorchDelay.backState) && Intrinsics.m30301c(this.countryCode, holographicTorchDelay.countryCode) && Intrinsics.m30301c(this.captureConfig, holographicTorchDelay.captureConfig) && Intrinsics.m30301c(this.cameraProperties, holographicTorchDelay.cameraProperties) && this.torchDurationMs == holographicTorchDelay.torchDurationMs && Intrinsics.m30301c(this.capturedImage, holographicTorchDelay.capturedImage) && this.holographicTorchEnabled == holographicTorchDelay.holographicTorchEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final C11060v getCameraProperties() {
            return this.cameraProperties;
        }

        public int hashCode() {
            int iHashCode = ((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str = this.countryCode;
            return ((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.captureConfig.hashCode()) * 31) + this.cameraProperties.hashCode()) * 31) + Integer.hashCode(this.torchDurationMs)) * 31) + this.capturedImage.hashCode()) * 31) + Boolean.hashCode(this.holographicTorchEnabled);
        }

        @NotNull
        public String toString() {
            return "HolographicTorchDelay(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", countryCode=" + this.countryCode + ", captureConfig=" + this.captureConfig + ", cameraProperties=" + this.cameraProperties + ", torchDurationMs=" + this.torchDurationMs + ", capturedImage=" + this.capturedImage + ", holographicTorchEnabled=" + this.holographicTorchEnabled + ")";
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: v */
        public void mo47212v() {
            super.mo47212v();
            Iterator<T> it = this.capturedImage.mo47337j3().iterator();
            while (it.hasNext()) {
                new File(((Frame) it.next()).getAbsoluteFilePath()).delete();
            }
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            dest.writeParcelable(this.captureConfig, flags);
            dest.writeParcelable(this.cameraProperties, flags);
            dest.writeInt(this.torchDurationMs);
            this.capturedImage.writeToParcel(dest, flags);
            dest.writeInt(this.holographicTorchEnabled ? 1 : 0);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HolographicTorchDelay(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @NotNull InterfaceC12168f captureConfig, @NotNull C11060v cameraProperties, int i11, @NotNull InterfaceC12208n.GovernmentIdImage capturedImage, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            Intrinsics.checkNotNullParameter(capturedImage, "capturedImage");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.captureConfig = captureConfig;
            this.cameraProperties = cameraProperties;
            this.torchDurationMs = i11;
            this.capturedImage = capturedImage;
            this.holographicTorchEnabled = z10;
        }
    }

    /* JADX INFO: renamed from: vo.j0$i, reason: from toString */
    @Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0090\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b*\u0010 J\u001a\u0010-\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\t\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00106R\u001a\u0010\r\u001a\u00020\f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b?\u0010JR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010)R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0010X\u0090\u0004¢\u0006\f\n\u0004\bR\u0010L\u001a\u0004\bS\u0010)¨\u0006T"}, m29992d2 = {"Lvo/j0$i;", "Lvo/j0$j;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/f;", "captureConfig", "idForReview", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "Lvo/j0;", "backState", "Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "submittingForAutoClassification", "countryCode", "<init>", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/n;Ljava/util/List;ILvo/j0;Lsn/v;Ljava/lang/String;ZLjava/lang/String;)V", "newValue", "L", "(Z)Lvo/j0$j;", BuildConfig.FLAVOR, "v", "()V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "M", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/n;Ljava/util/List;ILvo/j0;Lsn/v;Ljava/lang/String;ZLjava/lang/String;)Lvo/j0$i;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "H", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "Lvo/f;", "G", "()Lvo/f;", "e", "Lvo/n;", "J", "()Lvo/n;", "f", "C", "g", "I", "B", "h", "Lvo/j0;", "w", "()Lvo/j0;", "i", "Lsn/v;", "()Lsn/v;", "j", "Ljava/lang/String;", "O", "k", "Z", "P", "()Z", "l", "x", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ReviewCapturedImage extends j {

        @NotNull
        public static final Parcelable.Creator<ReviewCapturedImage> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12168f captureConfig;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12208n idForReview;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String error;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean submittingForAutoClassification;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: vo.j0$i$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<ReviewCapturedImage> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ReviewCapturedImage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(ReviewCapturedImage.class.getClassLoader()));
                }
                InterfaceC12168f interfaceC12168f = (InterfaceC12168f) parcel.readParcelable(ReviewCapturedImage.class.getClassLoader());
                InterfaceC12208n interfaceC12208n = (InterfaceC12208n) parcel.readParcelable(ReviewCapturedImage.class.getClassLoader());
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(ReviewCapturedImage.class.getClassLoader()));
                }
                return new ReviewCapturedImage(sideIdPartCreateFromParcel, arrayList, interfaceC12168f, interfaceC12208n, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(ReviewCapturedImage.class.getClassLoader()), (C11060v) parcel.readParcelable(ReviewCapturedImage.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ReviewCapturedImage[] newArray(int i10) {
                return new ReviewCapturedImage[i10];
            }
        }

        public /* synthetic */ ReviewCapturedImage(AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12208n interfaceC12208n, List list2, int i10, AbstractC12189j0 abstractC12189j0, C11060v c11060v, String str, boolean z10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(sideIdPart, list, interfaceC12168f, interfaceC12208n, list2, i10, abstractC12189j0, c11060v, (i11 & Barcode.FORMAT_QR_CODE) != 0 ? null : str, (i11 & Barcode.FORMAT_UPC_A) != 0 ? false : z10, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: N */
        public static /* synthetic */ ReviewCapturedImage m47271N(ReviewCapturedImage reviewCapturedImage, AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12208n interfaceC12208n, List list2, int i10, AbstractC12189j0 abstractC12189j0, C11060v c11060v, String str, boolean z10, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                sideIdPart = reviewCapturedImage.currentPart;
            }
            if ((i11 & 2) != 0) {
                list = reviewCapturedImage.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                interfaceC12168f = reviewCapturedImage.captureConfig;
            }
            if ((i11 & 8) != 0) {
                interfaceC12208n = reviewCapturedImage.idForReview;
            }
            if ((i11 & 16) != 0) {
                list2 = reviewCapturedImage.parts;
            }
            if ((i11 & 32) != 0) {
                i10 = reviewCapturedImage.partIndex;
            }
            if ((i11 & 64) != 0) {
                abstractC12189j0 = reviewCapturedImage.backState;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                c11060v = reviewCapturedImage.cameraProperties;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                str = reviewCapturedImage.error;
            }
            if ((i11 & Barcode.FORMAT_UPC_A) != 0) {
                z10 = reviewCapturedImage.submittingForAutoClassification;
            }
            if ((i11 & Barcode.FORMAT_UPC_E) != 0) {
                str2 = reviewCapturedImage.countryCode;
            }
            boolean z11 = z10;
            String str3 = str2;
            C11060v c11060v2 = c11060v;
            String str4 = str;
            int i12 = i10;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            List list3 = list2;
            InterfaceC12168f interfaceC12168f2 = interfaceC12168f;
            return reviewCapturedImage.m47276M(sideIdPart, list, interfaceC12168f2, interfaceC12208n, list3, i12, abstractC12189j1, c11060v2, str4, z11, str3);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: G, reason: from getter */
        public InterfaceC12168f getCaptureConfig() {
            return this.captureConfig;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: H, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public InterfaceC12208n getIdForReview() {
            return this.idForReview;
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: L */
        public j mo47275L(boolean newValue) {
            return m47271N(this, null, null, null, null, null, 0, null, null, null, newValue, null, 1535, null);
        }

        @NotNull
        /* JADX INFO: renamed from: M */
        public final ReviewCapturedImage m47276M(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12208n idForReview, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @NotNull C11060v cameraProperties, @Nullable String error, boolean submittingForAutoClassification, @Nullable String countryCode) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(idForReview, "idForReview");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            return new ReviewCapturedImage(currentPart, uploadingIds, captureConfig, idForReview, parts, partIndex, backState, cameraProperties, error, submittingForAutoClassification, countryCode);
        }

        @Nullable
        /* JADX INFO: renamed from: O, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: P, reason: from getter */
        public boolean getSubmittingForAutoClassification() {
            return this.submittingForAutoClassification;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewCapturedImage)) {
                return false;
            }
            ReviewCapturedImage reviewCapturedImage = (ReviewCapturedImage) other;
            return Intrinsics.m30301c(this.currentPart, reviewCapturedImage.currentPart) && Intrinsics.m30301c(this.uploadingIds, reviewCapturedImage.uploadingIds) && Intrinsics.m30301c(this.captureConfig, reviewCapturedImage.captureConfig) && Intrinsics.m30301c(this.idForReview, reviewCapturedImage.idForReview) && Intrinsics.m30301c(this.parts, reviewCapturedImage.parts) && this.partIndex == reviewCapturedImage.partIndex && Intrinsics.m30301c(this.backState, reviewCapturedImage.backState) && Intrinsics.m30301c(this.cameraProperties, reviewCapturedImage.cameraProperties) && Intrinsics.m30301c(this.error, reviewCapturedImage.error) && this.submittingForAutoClassification == reviewCapturedImage.submittingForAutoClassification && Intrinsics.m30301c(this.countryCode, reviewCapturedImage.countryCode);
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public C11060v getCameraProperties() {
            return this.cameraProperties;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.captureConfig.hashCode()) * 31) + this.idForReview.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (((iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31) + this.cameraProperties.hashCode()) * 31;
            String str = this.error;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.submittingForAutoClassification)) * 31;
            String str2 = this.countryCode;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReviewCapturedImage(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", captureConfig=" + this.captureConfig + ", idForReview=" + this.idForReview + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", cameraProperties=" + this.cameraProperties + ", error=" + this.error + ", submittingForAutoClassification=" + this.submittingForAutoClassification + ", countryCode=" + this.countryCode + ")";
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: v */
        public void mo47212v() {
            super.mo47212v();
            Iterator<T> it = getIdForReview().mo47337j3().iterator();
            while (it.hasNext()) {
                new File(((Frame) it.next()).getAbsoluteFilePath()).delete();
            }
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            dest.writeParcelable(this.captureConfig, flags);
            dest.writeParcelable(this.idForReview, flags);
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeParcelable(this.cameraProperties, flags);
            dest.writeString(this.error);
            dest.writeInt(this.submittingForAutoClassification ? 1 : 0);
            dest.writeString(this.countryCode);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ReviewCapturedImage(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12208n idForReview, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @NotNull C11060v cameraProperties, @Nullable String str, boolean z10, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(idForReview, "idForReview");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.captureConfig = captureConfig;
            this.idForReview = idForReview;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.cameraProperties = cameraProperties;
            this.error = str;
            this.submittingForAutoClassification = z10;
            this.countryCode = str2;
        }
    }

    /* JADX INFO: renamed from: vo.j0$j */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8 X \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a"}, m29992d2 = {"Lvo/j0$j;", "Lvo/j0;", "<init>", "()V", BuildConfig.FLAVOR, "newValue", "L", "(Z)Lvo/j0$j;", "Lvo/i3$a;", "H", "()Lvo/i3$a;", "currentPart", "Lvo/f;", "G", "()Lvo/f;", "captureConfig", "Lvo/n;", "J", "()Lvo/n;", "idForReview", "Lsn/v;", "f", "()Lsn/v;", "cameraProperties", "Lvo/j0$i;", "Lvo/j0$k;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class j extends AbstractC12189j0 {
        public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public abstract InterfaceC12168f getCaptureConfig();

        @NotNull
        /* JADX INFO: renamed from: H */
        public abstract AbstractC12187i3.SideIdPart getCurrentPart();

        @NotNull
        /* JADX INFO: renamed from: J */
        public abstract InterfaceC12208n getIdForReview();

        @NotNull
        /* JADX INFO: renamed from: L */
        public abstract j mo47275L(boolean newValue);

        @NotNull
        /* JADX INFO: renamed from: f */
        public abstract C11060v getCameraProperties();

        public j() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC12189j0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: B */
    public abstract int getPartIndex();

    @NotNull
    /* JADX INFO: renamed from: C */
    public abstract List<AbstractC12187i3> mo47208C();

    @NotNull
    /* JADX INFO: renamed from: D */
    public abstract List<InterfaceC12208n> mo47209D();

    /* JADX INFO: renamed from: F */
    public final void m47210F(boolean z10) {
        this.didGoBack = z10;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final AbstractC12189j0 m47211u(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this instanceof ReviewCapturedImage) {
            return ReviewCapturedImage.m47271N((ReviewCapturedImage) this, null, null, null, null, null, 0, null, null, error, false, null, 1791, null);
        }
        if (this instanceof ReviewSelectedImage) {
            return ReviewSelectedImage.m47282N((ReviewSelectedImage) this, null, null, null, null, null, null, 0, null, null, error, false, null, 3583, null);
        }
        if (this instanceof ChooseCaptureMethod) {
            return ChooseCaptureMethod.m47232H((ChooseCaptureMethod) this, null, null, null, 0, null, null, false, null, error, 255, null);
        }
        return this instanceof ShowInstructions ? ShowInstructions.m47289H((ShowInstructions) this, null, null, null, null, 0, null, null, error, 127, null) : this;
    }

    /* JADX INFO: renamed from: v */
    public void mo47212v() {
        Iterator<T> it = mo47209D().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((InterfaceC12208n) it.next()).mo47337j3().iterator();
            while (it2.hasNext()) {
                new File(((Frame) it2.next()).getAbsoluteFilePath()).delete();
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public abstract AbstractC12189j0 getBackState();

    @Nullable
    /* JADX INFO: renamed from: x */
    public abstract String getCountryCode();

    @NotNull
    /* JADX INFO: renamed from: y */
    public abstract AbstractC12187i3 getCurrentPart();

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getDidGoBack() {
        return this.didGoBack;
    }

    /* JADX INFO: renamed from: vo.j0$k, reason: from toString */
    @Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&J\u009c\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b+\u0010!J\u001a\u0010.\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\t\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010*R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\bC\u00105\u001a\u0004\bD\u00107R\u001a\u0010\u000f\u001a\u00020\u000e8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010!R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0010X\u0090\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b@\u0010NR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bO\u0010A\u001a\u0004\bP\u0010*R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bU\u0010A\u001a\u0004\bV\u0010*¨\u0006W"}, m29992d2 = {"Lvo/j0$k;", "Lvo/j0$j;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/f;", "captureConfig", "idForReview", BuildConfig.FLAVOR, "fileName", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "Lvo/j0;", "backState", "Lsn/v;", "cameraProperties", "error", BuildConfig.FLAVOR, "submittingForAutoClassification", "countryCode", "<init>", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/n;Ljava/lang/String;Ljava/util/List;ILvo/j0;Lsn/v;Ljava/lang/String;ZLjava/lang/String;)V", "newValue", "L", "(Z)Lvo/j0$j;", BuildConfig.FLAVOR, "v", "()V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "M", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/n;Ljava/lang/String;Ljava/util/List;ILvo/j0;Lsn/v;Ljava/lang/String;ZLjava/lang/String;)Lvo/j0$k;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "H", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "Lvo/f;", "G", "()Lvo/f;", "e", "Lvo/n;", "J", "()Lvo/n;", "f", "Ljava/lang/String;", "P", "g", "C", "h", "I", "B", "i", "Lvo/j0;", "w", "()Lvo/j0;", "j", "Lsn/v;", "()Lsn/v;", "k", "O", "l", "Z", "R", "()Z", "m", "x", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ReviewSelectedImage extends j {

        @NotNull
        public static final Parcelable.Creator<ReviewSelectedImage> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12168f captureConfig;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12208n idForReview;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String fileName;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String error;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean submittingForAutoClassification;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: vo.j0$k$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<ReviewSelectedImage> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ReviewSelectedImage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(ReviewSelectedImage.class.getClassLoader()));
                }
                InterfaceC12168f interfaceC12168f = (InterfaceC12168f) parcel.readParcelable(ReviewSelectedImage.class.getClassLoader());
                InterfaceC12208n interfaceC12208n = (InterfaceC12208n) parcel.readParcelable(ReviewSelectedImage.class.getClassLoader());
                String string = parcel.readString();
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(ReviewSelectedImage.class.getClassLoader()));
                }
                return new ReviewSelectedImage(sideIdPartCreateFromParcel, arrayList, interfaceC12168f, interfaceC12208n, string, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(ReviewSelectedImage.class.getClassLoader()), (C11060v) parcel.readParcelable(ReviewSelectedImage.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ReviewSelectedImage[] newArray(int i10) {
                return new ReviewSelectedImage[i10];
            }
        }

        public /* synthetic */ ReviewSelectedImage(AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12208n interfaceC12208n, String str, List list2, int i10, AbstractC12189j0 abstractC12189j0, C11060v c11060v, String str2, boolean z10, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(sideIdPart, list, interfaceC12168f, interfaceC12208n, str, list2, i10, abstractC12189j0, (i11 & Barcode.FORMAT_QR_CODE) != 0 ? new C11060v(null, null, null, 0, 0, 31, null) : c11060v, (i11 & Barcode.FORMAT_UPC_A) != 0 ? null : str2, (i11 & Barcode.FORMAT_UPC_E) != 0 ? false : z10, str3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: N */
        public static /* synthetic */ ReviewSelectedImage m47282N(ReviewSelectedImage reviewSelectedImage, AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12208n interfaceC12208n, String str, List list2, int i10, AbstractC12189j0 abstractC12189j0, C11060v c11060v, String str2, boolean z10, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                sideIdPart = reviewSelectedImage.currentPart;
            }
            if ((i11 & 2) != 0) {
                list = reviewSelectedImage.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                interfaceC12168f = reviewSelectedImage.captureConfig;
            }
            if ((i11 & 8) != 0) {
                interfaceC12208n = reviewSelectedImage.idForReview;
            }
            if ((i11 & 16) != 0) {
                str = reviewSelectedImage.fileName;
            }
            if ((i11 & 32) != 0) {
                list2 = reviewSelectedImage.parts;
            }
            if ((i11 & 64) != 0) {
                i10 = reviewSelectedImage.partIndex;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                abstractC12189j0 = reviewSelectedImage.backState;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                c11060v = reviewSelectedImage.cameraProperties;
            }
            if ((i11 & Barcode.FORMAT_UPC_A) != 0) {
                str2 = reviewSelectedImage.error;
            }
            if ((i11 & Barcode.FORMAT_UPC_E) != 0) {
                z10 = reviewSelectedImage.submittingForAutoClassification;
            }
            if ((i11 & Barcode.FORMAT_PDF417) != 0) {
                str3 = reviewSelectedImage.countryCode;
            }
            boolean z11 = z10;
            String str4 = str3;
            C11060v c11060v2 = c11060v;
            String str5 = str2;
            int i12 = i10;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            String str6 = str;
            List list3 = list2;
            return reviewSelectedImage.m47283M(sideIdPart, list, interfaceC12168f, interfaceC12208n, str6, list3, i12, abstractC12189j1, c11060v2, str5, z11, str4);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: G, reason: from getter */
        public InterfaceC12168f getCaptureConfig() {
            return this.captureConfig;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: H, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public InterfaceC12208n getIdForReview() {
            return this.idForReview;
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: L */
        public j mo47275L(boolean newValue) {
            return m47282N(this, null, null, null, null, null, null, 0, null, null, null, newValue, null, 3071, null);
        }

        @NotNull
        /* JADX INFO: renamed from: M */
        public final ReviewSelectedImage m47283M(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12208n idForReview, @Nullable String fileName, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @NotNull C11060v cameraProperties, @Nullable String error, boolean submittingForAutoClassification, @Nullable String countryCode) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(idForReview, "idForReview");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            return new ReviewSelectedImage(currentPart, uploadingIds, captureConfig, idForReview, fileName, parts, partIndex, backState, cameraProperties, error, submittingForAutoClassification, countryCode);
        }

        @Nullable
        /* JADX INFO: renamed from: O, reason: from getter */
        public final String getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: P, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: R, reason: from getter */
        public boolean getSubmittingForAutoClassification() {
            return this.submittingForAutoClassification;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewSelectedImage)) {
                return false;
            }
            ReviewSelectedImage reviewSelectedImage = (ReviewSelectedImage) other;
            return Intrinsics.m30301c(this.currentPart, reviewSelectedImage.currentPart) && Intrinsics.m30301c(this.uploadingIds, reviewSelectedImage.uploadingIds) && Intrinsics.m30301c(this.captureConfig, reviewSelectedImage.captureConfig) && Intrinsics.m30301c(this.idForReview, reviewSelectedImage.idForReview) && Intrinsics.m30301c(this.fileName, reviewSelectedImage.fileName) && Intrinsics.m30301c(this.parts, reviewSelectedImage.parts) && this.partIndex == reviewSelectedImage.partIndex && Intrinsics.m30301c(this.backState, reviewSelectedImage.backState) && Intrinsics.m30301c(this.cameraProperties, reviewSelectedImage.cameraProperties) && Intrinsics.m30301c(this.error, reviewSelectedImage.error) && this.submittingForAutoClassification == reviewSelectedImage.submittingForAutoClassification && Intrinsics.m30301c(this.countryCode, reviewSelectedImage.countryCode);
        }

        @Override // p509vo.AbstractC12189j0.j
        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public C11060v getCameraProperties() {
            return this.cameraProperties;
        }

        public int hashCode() {
            int iHashCode = ((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.captureConfig.hashCode()) * 31) + this.idForReview.hashCode()) * 31;
            String str = this.fileName;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode3 = (((iHashCode2 + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31) + this.cameraProperties.hashCode()) * 31;
            String str2 = this.error;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.submittingForAutoClassification)) * 31;
            String str3 = this.countryCode;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReviewSelectedImage(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", captureConfig=" + this.captureConfig + ", idForReview=" + this.idForReview + ", fileName=" + this.fileName + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", cameraProperties=" + this.cameraProperties + ", error=" + this.error + ", submittingForAutoClassification=" + this.submittingForAutoClassification + ", countryCode=" + this.countryCode + ")";
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: v */
        public void mo47212v() {
            super.mo47212v();
            Iterator<T> it = getIdForReview().mo47337j3().iterator();
            while (it.hasNext()) {
                new File(((Frame) it.next()).getAbsoluteFilePath()).delete();
            }
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            dest.writeParcelable(this.captureConfig, flags);
            dest.writeParcelable(this.idForReview, flags);
            dest.writeString(this.fileName);
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeParcelable(this.cameraProperties, flags);
            dest.writeString(this.error);
            dest.writeInt(this.submittingForAutoClassification ? 1 : 0);
            dest.writeString(this.countryCode);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ReviewSelectedImage(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12208n idForReview, @Nullable String str, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @NotNull C11060v cameraProperties, @Nullable String str2, boolean z10, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(idForReview, "idForReview");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.captureConfig = captureConfig;
            this.idForReview = idForReview;
            this.fileName = str;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.cameraProperties = cameraProperties;
            this.error = str2;
            this.submittingForAutoClassification = z10;
            this.countryCode = str3;
        }
    }

    /* JADX INFO: renamed from: vo.j0$m, reason: from toString */
    @Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0092\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b$\u0010\u0019J\u001a\u0010'\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\b\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u001a\u0010\u000b\u001a\u00020\n8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010#R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b7\u0010IR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006N"}, m29992d2 = {"Lvo/j0$m;", "Lvo/j0;", "Lvo/d3;", "id", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/i3;", "currentPart", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Ldp/c;", "governmentIdRequestArguments", "webRtcObjectId", "Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "hasSubmitted", "<init>", "(Lvo/d3;Ljava/util/List;Lvo/i3;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ldp/c;Ljava/lang/String;Lsn/v;Z)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/d3;Ljava/util/List;Lvo/i3;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ldp/c;Ljava/lang/String;Lsn/v;Z)Lvo/j0$m;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/d3;", "getId", "()Lvo/d3;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "Lvo/i3;", "y", "()Lvo/i3;", "e", "C", "f", "I", "B", "g", "Lvo/j0;", "w", "()Lvo/j0;", "h", "Ljava/lang/String;", "x", "i", "Ldp/c;", "J", "()Ldp/c;", "j", "M", "k", "Lsn/v;", "()Lsn/v;", "l", "Z", "L", "()Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Submit extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<Submit> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdConfig id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3 currentPart;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final GovernmentIdRequestArguments governmentIdRequestArguments;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String webRtcObjectId;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean hasSubmitted;

        /* JADX INFO: renamed from: vo.j0$m$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<Submit> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Submit createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                IdConfig idConfigCreateFromParcel = IdConfig.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(Submit.class.getClassLoader()));
                }
                AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) parcel.readParcelable(Submit.class.getClassLoader());
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(Submit.class.getClassLoader()));
                }
                return new Submit(idConfigCreateFromParcel, arrayList, abstractC12187i3, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(Submit.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : GovernmentIdRequestArguments.CREATOR.createFromParcel(parcel), parcel.readString(), (C11060v) parcel.readParcelable(Submit.class.getClassLoader()), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Submit[] newArray(int i10) {
                return new Submit[i10];
            }
        }

        public /* synthetic */ Submit(IdConfig idConfig, List list, AbstractC12187i3 abstractC12187i3, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, GovernmentIdRequestArguments governmentIdRequestArguments, String str2, C11060v c11060v, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(idConfig, list, (i11 & 4) != 0 ? new AbstractC12187i3.SideIdPart(IdConfig.e.Front) : abstractC12187i3, list2, i10, (i11 & 32) != 0 ? null : abstractC12189j0, str, (i11 & Barcode.FORMAT_ITF) != 0 ? null : governmentIdRequestArguments, str2, c11060v, (i11 & Barcode.FORMAT_UPC_E) != 0 ? false : z10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ Submit m47294H(Submit submit, IdConfig idConfig, List list, AbstractC12187i3 abstractC12187i3, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, GovernmentIdRequestArguments governmentIdRequestArguments, String str2, C11060v c11060v, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                idConfig = submit.id;
            }
            if ((i11 & 2) != 0) {
                list = submit.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                abstractC12187i3 = submit.currentPart;
            }
            if ((i11 & 8) != 0) {
                list2 = submit.parts;
            }
            if ((i11 & 16) != 0) {
                i10 = submit.partIndex;
            }
            if ((i11 & 32) != 0) {
                abstractC12189j0 = submit.backState;
            }
            if ((i11 & 64) != 0) {
                str = submit.countryCode;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                governmentIdRequestArguments = submit.governmentIdRequestArguments;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                str2 = submit.webRtcObjectId;
            }
            if ((i11 & Barcode.FORMAT_UPC_A) != 0) {
                c11060v = submit.cameraProperties;
            }
            if ((i11 & Barcode.FORMAT_UPC_E) != 0) {
                z10 = submit.hasSubmitted;
            }
            C11060v c11060v2 = c11060v;
            boolean z11 = z10;
            GovernmentIdRequestArguments governmentIdRequestArguments2 = governmentIdRequestArguments;
            String str3 = str2;
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            String str4 = str;
            int i12 = i10;
            AbstractC12187i3 abstractC12187i4 = abstractC12187i3;
            return submit.m47295G(idConfig, list, abstractC12187i4, list2, i12, abstractC12189j1, str4, governmentIdRequestArguments2, str3, c11060v2, z11);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final Submit m47295G(@NotNull IdConfig id2, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull AbstractC12187i3 currentPart, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @Nullable String countryCode, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, @Nullable String webRtcObjectId, @NotNull C11060v cameraProperties, boolean hasSubmitted) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            return new Submit(id2, uploadingIds, currentPart, parts, partIndex, backState, countryCode, governmentIdRequestArguments, webRtcObjectId, cameraProperties, hasSubmitted);
        }

        @Nullable
        /* JADX INFO: renamed from: J, reason: from getter */
        public final GovernmentIdRequestArguments getGovernmentIdRequestArguments() {
            return this.governmentIdRequestArguments;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final boolean getHasSubmitted() {
            return this.hasSubmitted;
        }

        @Nullable
        /* JADX INFO: renamed from: M, reason: from getter */
        public final String getWebRtcObjectId() {
            return this.webRtcObjectId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Submit)) {
                return false;
            }
            Submit submit = (Submit) other;
            return Intrinsics.m30301c(this.id, submit.id) && Intrinsics.m30301c(this.uploadingIds, submit.uploadingIds) && Intrinsics.m30301c(this.currentPart, submit.currentPart) && Intrinsics.m30301c(this.parts, submit.parts) && this.partIndex == submit.partIndex && Intrinsics.m30301c(this.backState, submit.backState) && Intrinsics.m30301c(this.countryCode, submit.countryCode) && Intrinsics.m30301c(this.governmentIdRequestArguments, submit.governmentIdRequestArguments) && Intrinsics.m30301c(this.webRtcObjectId, submit.webRtcObjectId) && Intrinsics.m30301c(this.cameraProperties, submit.cameraProperties) && this.hasSubmitted == submit.hasSubmitted;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final C11060v getCameraProperties() {
            return this.cameraProperties;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.id.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.currentPart.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str = this.countryCode;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            GovernmentIdRequestArguments governmentIdRequestArguments = this.governmentIdRequestArguments;
            int iHashCode4 = (iHashCode3 + (governmentIdRequestArguments == null ? 0 : governmentIdRequestArguments.hashCode())) * 31;
            String str2 = this.webRtcObjectId;
            return ((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.cameraProperties.hashCode()) * 31) + Boolean.hashCode(this.hasSubmitted);
        }

        @NotNull
        public String toString() {
            return "Submit(id=" + this.id + ", uploadingIds=" + this.uploadingIds + ", currentPart=" + this.currentPart + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", countryCode=" + this.countryCode + ", governmentIdRequestArguments=" + this.governmentIdRequestArguments + ", webRtcObjectId=" + this.webRtcObjectId + ", cameraProperties=" + this.cameraProperties + ", hasSubmitted=" + this.hasSubmitted + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.id.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            dest.writeParcelable(this.currentPart, flags);
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            GovernmentIdRequestArguments governmentIdRequestArguments = this.governmentIdRequestArguments;
            if (governmentIdRequestArguments == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                governmentIdRequestArguments.writeToParcel(dest, flags);
            }
            dest.writeString(this.webRtcObjectId);
            dest.writeParcelable(this.cameraProperties, flags);
            dest.writeInt(this.hasSubmitted ? 1 : 0);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: y, reason: from getter */
        public AbstractC12187i3 getCurrentPart() {
            return this.currentPart;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Submit(@NotNull IdConfig id2, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull AbstractC12187i3 currentPart, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, @Nullable String str2, @NotNull C11060v cameraProperties, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            this.id = id2;
            this.uploadingIds = uploadingIds;
            this.currentPart = currentPart;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.governmentIdRequestArguments = governmentIdRequestArguments;
            this.webRtcObjectId = str2;
            this.cameraProperties = cameraProperties;
            this.hasSubmitted = z10;
        }
    }

    /* JADX INFO: renamed from: vo.j0$n, reason: from toString */
    @Metadata(m29991d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B§\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u001d\u0010,\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000f¢\u0006\u0004\b,\u0010-JÄ\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eHÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b2\u0010(J\u001a\u00105\u001a\u00020\u00182\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R\u001a\u0010\u0005\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\bG\u0010<\u001a\u0004\bH\u0010>R\u001a\u0010\u0010\u001a\u00020\u000f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u00101R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010\u001a\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010\\\u001a\u0004\b`\u0010^R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\ba\u0010U\u001a\u0004\bb\u00101R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006¢\u0006\u0012\n\u0004\bg\u0010h\u0012\u0004\bk\u0010l\u001a\u0004\bi\u0010j¨\u0006m"}, m29992d2 = {"Lvo/j0$n;", "Lvo/j0;", "Lvo/e;", "Lvo/b;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/f;", "captureConfig", "Lvo/y3$b$a;", "manualCapture", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "backState", "Lip/x;", "webRtcState", BuildConfig.FLAVOR, "webRtcJwt", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "checkCameraPermissions", "checkAudioPermissions", "countryCode", "Lcp/d;", "hint", "Lkotlin/Function0;", BuildConfig.FLAVOR, "webRtcConnectionEstablished", "<init>", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/y3$b$a;Ljava/util/List;ILvo/j0;Lip/x;Ljava/lang/String;Ljava/lang/Throwable;ZZLjava/lang/String;Lcp/d;Lkotlin/jvm/functions/Function0;)V", "newValue", "r", "(Z)Lvo/j0;", "q", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "(Lvo/i3$a;Ljava/util/List;Lvo/f;Lvo/y3$b$a;Ljava/util/List;ILvo/j0;Lip/x;Ljava/lang/String;Ljava/lang/Throwable;ZZLjava/lang/String;Lcp/d;Lkotlin/jvm/functions/Function0;)Lvo/j0$n;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "P", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "Lvo/f;", "M", "()Lvo/f;", "e", "Lvo/y3$b$a;", "T", "()Lvo/y3$b$a;", "f", "C", "g", "I", "B", "h", "Lvo/j0;", "w", "()Lvo/j0;", "i", "Lip/x;", "W", "()Lip/x;", "j", "Ljava/lang/String;", "V", "k", "Ljava/lang/Throwable;", "R", "()Ljava/lang/Throwable;", "l", "Z", "O", "()Z", "m", "N", "n", "x", "o", "Lcp/d;", "S", "()Lcp/d;", "p", "Lkotlin/jvm/functions/Function0;", "U", "()Lkotlin/jvm/functions/Function0;", "getWebRtcConnectionEstablished$annotations", "()V", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class WaitForAutocapture extends AbstractC12189j0 implements InterfaceC12163e, InterfaceC12148b {

        @NotNull
        public static final Parcelable.Creator<WaitForAutocapture> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12168f captureConfig;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12267y3.b.a manualCapture;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final EnumC6648x webRtcState;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String webRtcJwt;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final Throwable error;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean checkCameraPermissions;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean checkAudioPermissions;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final InterfaceC3433d hint;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> webRtcConnectionEstablished;

        /* JADX INFO: renamed from: vo.j0$n$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<WaitForAutocapture> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WaitForAutocapture createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(WaitForAutocapture.class.getClassLoader()));
                }
                InterfaceC12168f interfaceC12168f = (InterfaceC12168f) parcel.readParcelable(WaitForAutocapture.class.getClassLoader());
                InterfaceC12267y3.b.a aVarValueOf = InterfaceC12267y3.b.a.valueOf(parcel.readString());
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(WaitForAutocapture.class.getClassLoader()));
                }
                return new WaitForAutocapture(sideIdPartCreateFromParcel, arrayList, interfaceC12168f, aVarValueOf, arrayList2, parcel.readInt(), (AbstractC12189j0) parcel.readParcelable(WaitForAutocapture.class.getClassLoader()), parcel.readInt() == 0 ? null : EnumC6648x.valueOf(parcel.readString()), parcel.readString(), (Throwable) parcel.readSerializable(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), (InterfaceC3433d) parcel.readParcelable(WaitForAutocapture.class.getClassLoader()), null, 16384, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WaitForAutocapture[] newArray(int i10) {
                return new WaitForAutocapture[i10];
            }
        }

        public /* synthetic */ WaitForAutocapture(AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12267y3.b.a aVar, List list2, int i10, AbstractC12189j0 abstractC12189j0, EnumC6648x enumC6648x, String str, Throwable th2, boolean z10, boolean z11, String str2, InterfaceC3433d interfaceC3433d, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(sideIdPart, list, interfaceC12168f, aVar, list2, i10, abstractC12189j0, enumC6648x, str, (i11 & Barcode.FORMAT_UPC_A) != 0 ? null : th2, (i11 & Barcode.FORMAT_UPC_E) != 0 ? true : z10, (i11 & Barcode.FORMAT_PDF417) != 0 ? true : z11, str2, (i11 & 8192) != 0 ? null : interfaceC3433d, (i11 & 16384) != 0 ? new Function0() { // from class: vo.k0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractC12189j0.WaitForAutocapture.m47303H();
                }
            } : function0);
        }

        /* JADX INFO: renamed from: H */
        public static final Unit m47303H() {
            return Unit.f28062a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: L */
        public static /* synthetic */ WaitForAutocapture m47304L(WaitForAutocapture waitForAutocapture, AbstractC12187i3.SideIdPart sideIdPart, List list, InterfaceC12168f interfaceC12168f, InterfaceC12267y3.b.a aVar, List list2, int i10, AbstractC12189j0 abstractC12189j0, EnumC6648x enumC6648x, String str, Throwable th2, boolean z10, boolean z11, String str2, InterfaceC3433d interfaceC3433d, Function0 function0, int i11, Object obj) {
            return waitForAutocapture.m47305J((i11 & 1) != 0 ? waitForAutocapture.currentPart : sideIdPart, (i11 & 2) != 0 ? waitForAutocapture.uploadingIds : list, (i11 & 4) != 0 ? waitForAutocapture.captureConfig : interfaceC12168f, (i11 & 8) != 0 ? waitForAutocapture.manualCapture : aVar, (i11 & 16) != 0 ? waitForAutocapture.parts : list2, (i11 & 32) != 0 ? waitForAutocapture.partIndex : i10, (i11 & 64) != 0 ? waitForAutocapture.backState : abstractC12189j0, (i11 & Barcode.FORMAT_ITF) != 0 ? waitForAutocapture.webRtcState : enumC6648x, (i11 & Barcode.FORMAT_QR_CODE) != 0 ? waitForAutocapture.webRtcJwt : str, (i11 & Barcode.FORMAT_UPC_A) != 0 ? waitForAutocapture.error : th2, (i11 & Barcode.FORMAT_UPC_E) != 0 ? waitForAutocapture.checkCameraPermissions : z10, (i11 & Barcode.FORMAT_PDF417) != 0 ? waitForAutocapture.checkAudioPermissions : z11, (i11 & Barcode.FORMAT_AZTEC) != 0 ? waitForAutocapture.countryCode : str2, (i11 & 8192) != 0 ? waitForAutocapture.hint : interfaceC3433d, (i11 & 16384) != 0 ? waitForAutocapture.webRtcConnectionEstablished : function0);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: J */
        public final WaitForAutocapture m47305J(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12267y3.b.a manualCapture, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable AbstractC12189j0 backState, @Nullable EnumC6648x webRtcState, @Nullable String webRtcJwt, @Nullable Throwable error, boolean checkCameraPermissions, boolean checkAudioPermissions, @Nullable String countryCode, @Nullable InterfaceC3433d hint, @NotNull Function0<Unit> webRtcConnectionEstablished) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(manualCapture, "manualCapture");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(webRtcConnectionEstablished, "webRtcConnectionEstablished");
            return new WaitForAutocapture(currentPart, uploadingIds, captureConfig, manualCapture, parts, partIndex, backState, webRtcState, webRtcJwt, error, checkCameraPermissions, checkAudioPermissions, countryCode, hint, webRtcConnectionEstablished);
        }

        @NotNull
        /* JADX INFO: renamed from: M, reason: from getter */
        public final InterfaceC12168f getCaptureConfig() {
            return this.captureConfig;
        }

        /* JADX INFO: renamed from: N, reason: from getter */
        public boolean getCheckAudioPermissions() {
            return this.checkAudioPermissions;
        }

        /* JADX INFO: renamed from: O, reason: from getter */
        public boolean getCheckCameraPermissions() {
            return this.checkCameraPermissions;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: P, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @Nullable
        /* JADX INFO: renamed from: R, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: S, reason: from getter */
        public final InterfaceC3433d getHint() {
            return this.hint;
        }

        @NotNull
        /* JADX INFO: renamed from: T, reason: from getter */
        public final InterfaceC12267y3.b.a getManualCapture() {
            return this.manualCapture;
        }

        @NotNull
        /* JADX INFO: renamed from: U */
        public final Function0<Unit> m47313U() {
            return this.webRtcConnectionEstablished;
        }

        @Nullable
        /* JADX INFO: renamed from: V, reason: from getter */
        public final String getWebRtcJwt() {
            return this.webRtcJwt;
        }

        @Nullable
        /* JADX INFO: renamed from: W, reason: from getter */
        public final EnumC6648x getWebRtcState() {
            return this.webRtcState;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitForAutocapture)) {
                return false;
            }
            WaitForAutocapture waitForAutocapture = (WaitForAutocapture) other;
            return Intrinsics.m30301c(this.currentPart, waitForAutocapture.currentPart) && Intrinsics.m30301c(this.uploadingIds, waitForAutocapture.uploadingIds) && Intrinsics.m30301c(this.captureConfig, waitForAutocapture.captureConfig) && this.manualCapture == waitForAutocapture.manualCapture && Intrinsics.m30301c(this.parts, waitForAutocapture.parts) && this.partIndex == waitForAutocapture.partIndex && Intrinsics.m30301c(this.backState, waitForAutocapture.backState) && this.webRtcState == waitForAutocapture.webRtcState && Intrinsics.m30301c(this.webRtcJwt, waitForAutocapture.webRtcJwt) && Intrinsics.m30301c(this.error, waitForAutocapture.error) && this.checkCameraPermissions == waitForAutocapture.checkCameraPermissions && this.checkAudioPermissions == waitForAutocapture.checkAudioPermissions && Intrinsics.m30301c(this.countryCode, waitForAutocapture.countryCode) && Intrinsics.m30301c(this.hint, waitForAutocapture.hint) && Intrinsics.m30301c(this.webRtcConnectionEstablished, waitForAutocapture.webRtcConnectionEstablished);
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.captureConfig.hashCode()) * 31) + this.manualCapture.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            EnumC6648x enumC6648x = this.webRtcState;
            int iHashCode3 = (iHashCode2 + (enumC6648x == null ? 0 : enumC6648x.hashCode())) * 31;
            String str = this.webRtcJwt;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Throwable th2 = this.error;
            int iHashCode5 = (((((iHashCode4 + (th2 == null ? 0 : th2.hashCode())) * 31) + Boolean.hashCode(this.checkCameraPermissions)) * 31) + Boolean.hashCode(this.checkAudioPermissions)) * 31;
            String str2 = this.countryCode;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            InterfaceC3433d interfaceC3433d = this.hint;
            return ((iHashCode6 + (interfaceC3433d != null ? interfaceC3433d.hashCode() : 0)) * 31) + this.webRtcConnectionEstablished.hashCode();
        }

        @Override // p509vo.InterfaceC12148b
        @NotNull
        /* JADX INFO: renamed from: q */
        public AbstractC12189j0 mo46840q(boolean newValue) {
            return m47304L(this, null, null, null, null, null, 0, null, null, null, null, false, newValue, null, null, null, 30719, null);
        }

        @Override // p509vo.InterfaceC12163e
        @NotNull
        /* JADX INFO: renamed from: r */
        public AbstractC12189j0 mo47150r(boolean newValue) {
            return m47304L(this, null, null, null, null, null, 0, null, null, null, null, newValue, false, null, null, null, 31743, null);
        }

        @NotNull
        public String toString() {
            return "WaitForAutocapture(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", captureConfig=" + this.captureConfig + ", manualCapture=" + this.manualCapture + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", webRtcState=" + this.webRtcState + ", webRtcJwt=" + this.webRtcJwt + ", error=" + this.error + ", checkCameraPermissions=" + this.checkCameraPermissions + ", checkAudioPermissions=" + this.checkAudioPermissions + ", countryCode=" + this.countryCode + ", hint=" + this.hint + ", webRtcConnectionEstablished=" + this.webRtcConnectionEstablished + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            dest.writeParcelable(this.captureConfig, flags);
            dest.writeString(this.manualCapture.name());
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            EnumC6648x enumC6648x = this.webRtcState;
            if (enumC6648x == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(enumC6648x.name());
            }
            dest.writeString(this.webRtcJwt);
            dest.writeSerializable(this.error);
            dest.writeInt(this.checkCameraPermissions ? 1 : 0);
            dest.writeInt(this.checkAudioPermissions ? 1 : 0);
            dest.writeString(this.countryCode);
            dest.writeParcelable(this.hint, flags);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public WaitForAutocapture(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull InterfaceC12168f captureConfig, @NotNull InterfaceC12267y3.b.a manualCapture, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable EnumC6648x enumC6648x, @Nullable String str, @Nullable Throwable th2, boolean z10, boolean z11, @Nullable String str2, @Nullable InterfaceC3433d interfaceC3433d, @NotNull Function0<Unit> webRtcConnectionEstablished) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            Intrinsics.checkNotNullParameter(manualCapture, "manualCapture");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(webRtcConnectionEstablished, "webRtcConnectionEstablished");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.captureConfig = captureConfig;
            this.manualCapture = manualCapture;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.webRtcState = enumC6648x;
            this.webRtcJwt = str;
            this.error = th2;
            this.checkCameraPermissions = z10;
            this.checkAudioPermissions = z11;
            this.countryCode = str2;
            this.hint = interfaceC3433d;
            this.webRtcConnectionEstablished = webRtcConnectionEstablished;
        }
    }

    public AbstractC12189j0() {
    }

    /* JADX INFO: renamed from: vo.j0$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u001a\u0010\n\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010#R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b?\u00101R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\bD\u0010/\u001a\u0004\bE\u00101R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bF\u0010<\u001a\u0004\bG\u0010#R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bH\u0010<\u001a\u0004\bI\u0010#R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006N"}, m29992d2 = {"Lvo/j0$a;", "Lvo/j0;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", "backState", BuildConfig.FLAVOR, "countryCode", "Lvo/m;", "captureFrames", "Lsn/v;", "cameraProperties", "Lvo/f3;", "idConfigsForCountry", "selectedCountryCode", "selectedIdClass", "Lvo/c;", "errorType", "<init>", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILvo/j0;Ljava/lang/String;Ljava/util/List;Lsn/v;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lvo/c;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "H", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "I", "B", "f", "Lvo/j0;", "w", "()Lvo/j0;", "g", "Ljava/lang/String;", "x", "h", "G", "i", "Lsn/v;", "getCameraProperties", "()Lsn/v;", "j", "L", "k", "getSelectedCountryCode", "l", "getSelectedIdClass", "m", "Lvo/c;", "J", "()Lvo/c;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class AutoClassificationError extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<AutoClassificationError> CREATOR = new C14256a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Frame> captureFrames;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final C11060v cameraProperties;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<IdConfigForCountry> idConfigsForCountry;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String selectedCountryCode;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final String selectedIdClass;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC12153c errorType;

        /* JADX INFO: renamed from: vo.j0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14256a implements Parcelable.Creator<AutoClassificationError> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AutoClassificationError createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(AutoClassificationError.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(AutoClassificationError.class.getClassLoader()));
                }
                int i14 = parcel.readInt();
                AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) parcel.readParcelable(AutoClassificationError.class.getClassLoader());
                String string = parcel.readString();
                int i15 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(Frame.CREATOR.createFromParcel(parcel));
                }
                C11060v c11060v = (C11060v) parcel.readParcelable(AutoClassificationError.class.getClassLoader());
                int i17 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList4.add(IdConfigForCountry.CREATOR.createFromParcel(parcel));
                }
                return new AutoClassificationError(sideIdPartCreateFromParcel, arrayList, arrayList2, i14, abstractC12189j0, string, arrayList3, c11060v, arrayList4, parcel.readString(), parcel.readString(), EnumC12153c.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AutoClassificationError[] newArray(int i10) {
                return new AutoClassificationError[i10];
            }
        }

        public /* synthetic */ AutoClassificationError(AbstractC12187i3.SideIdPart sideIdPart, List list, List list2, int i10, AbstractC12189j0 abstractC12189j0, String str, List list3, C11060v c11060v, List list4, String str2, String str3, EnumC12153c enumC12153c, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? new AbstractC12187i3.SideIdPart(IdConfig.e.Front) : sideIdPart, (i11 & 2) != 0 ? C7220p.m30215k() : list, list2, i10, abstractC12189j0, str, list3, c11060v, list4, (i11 & Barcode.FORMAT_UPC_A) != 0 ? null : str2, (i11 & Barcode.FORMAT_UPC_E) != 0 ? null : str3, enumC12153c);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final List<Frame> m47217G() {
            return this.captureFrames;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: H, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public final EnumC12153c getErrorType() {
            return this.errorType;
        }

        @NotNull
        /* JADX INFO: renamed from: L */
        public final List<IdConfigForCountry> m47220L() {
            return this.idConfigsForCountry;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoClassificationError)) {
                return false;
            }
            AutoClassificationError autoClassificationError = (AutoClassificationError) other;
            return Intrinsics.m30301c(this.currentPart, autoClassificationError.currentPart) && Intrinsics.m30301c(this.uploadingIds, autoClassificationError.uploadingIds) && Intrinsics.m30301c(this.parts, autoClassificationError.parts) && this.partIndex == autoClassificationError.partIndex && Intrinsics.m30301c(this.backState, autoClassificationError.backState) && Intrinsics.m30301c(this.countryCode, autoClassificationError.countryCode) && Intrinsics.m30301c(this.captureFrames, autoClassificationError.captureFrames) && Intrinsics.m30301c(this.cameraProperties, autoClassificationError.cameraProperties) && Intrinsics.m30301c(this.idConfigsForCountry, autoClassificationError.idConfigsForCountry) && Intrinsics.m30301c(this.selectedCountryCode, autoClassificationError.selectedCountryCode) && Intrinsics.m30301c(this.selectedIdClass, autoClassificationError.selectedIdClass) && this.errorType == autoClassificationError.errorType;
        }

        public int hashCode() {
            int iHashCode = ((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str = this.countryCode;
            int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.captureFrames.hashCode()) * 31) + this.cameraProperties.hashCode()) * 31) + this.idConfigsForCountry.hashCode()) * 31;
            String str2 = this.selectedCountryCode;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.selectedIdClass;
            return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.errorType.hashCode();
        }

        @NotNull
        public String toString() {
            return "AutoClassificationError(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", backState=" + this.backState + ", countryCode=" + this.countryCode + ", captureFrames=" + this.captureFrames + ", cameraProperties=" + this.cameraProperties + ", idConfigsForCountry=" + this.idConfigsForCountry + ", selectedCountryCode=" + this.selectedCountryCode + ", selectedIdClass=" + this.selectedIdClass + ", errorType=" + this.errorType + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.countryCode);
            List<Frame> list3 = this.captureFrames;
            dest.writeInt(list3.size());
            Iterator<Frame> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.cameraProperties, flags);
            List<IdConfigForCountry> list4 = this.idConfigsForCountry;
            dest.writeInt(list4.size());
            Iterator<IdConfigForCountry> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.selectedCountryCode);
            dest.writeString(this.selectedIdClass);
            dest.writeString(this.errorType.name());
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AutoClassificationError(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str, @NotNull List<Frame> captureFrames, @NotNull C11060v cameraProperties, @NotNull List<IdConfigForCountry> idConfigsForCountry, @Nullable String str2, @Nullable String str3, @NotNull EnumC12153c errorType) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureFrames, "captureFrames");
            Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
            Intrinsics.checkNotNullParameter(idConfigsForCountry, "idConfigsForCountry");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.partIndex = i10;
            this.backState = abstractC12189j0;
            this.countryCode = str;
            this.captureFrames = captureFrames;
            this.cameraProperties = cameraProperties;
            this.idConfigsForCountry = idConfigsForCountry;
            this.selectedCountryCode = str2;
            this.selectedIdClass = str3;
            this.errorType = errorType;
        }
    }

    /* JADX INFO: renamed from: vo.j0$c, reason: from toString */
    @Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ|\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\u0016J\u001a\u0010$\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u001a\u0010\n\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010 R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bC\u0010 ¨\u0006D"}, m29992d2 = {"Lvo/j0$c;", "Lvo/j0;", "Lvo/i3$a;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "partIndex", BuildConfig.FLAVOR, "countryCode", "Lvo/f;", "captureConfig", BuildConfig.FLAVOR, "choosingDocumentToUpload", "backState", "error", "<init>", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Lvo/f;ZLvo/j0;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/i3$a;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Lvo/f;ZLvo/j0;Ljava/lang/String;)Lvo/j0$c;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3$a;", "M", "()Lvo/i3$a;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "I", "B", "f", "Ljava/lang/String;", "x", "g", "Lvo/f;", "J", "()Lvo/f;", "h", "Z", "L", "()Z", "i", "Lvo/j0;", "w", "()Lvo/j0;", "j", "N", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ChooseCaptureMethod extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<ChooseCaptureMethod> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3.SideIdPart currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12168f captureConfig;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean choosingDocumentToUpload;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String error;

        /* JADX INFO: renamed from: vo.j0$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<ChooseCaptureMethod> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ChooseCaptureMethod createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3.SideIdPart sideIdPartCreateFromParcel = AbstractC12187i3.SideIdPart.CREATOR.createFromParcel(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(ChooseCaptureMethod.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(ChooseCaptureMethod.class.getClassLoader()));
                }
                return new ChooseCaptureMethod(sideIdPartCreateFromParcel, arrayList, arrayList2, parcel.readInt(), parcel.readString(), (InterfaceC12168f) parcel.readParcelable(ChooseCaptureMethod.class.getClassLoader()), parcel.readInt() != 0, (AbstractC12189j0) parcel.readParcelable(ChooseCaptureMethod.class.getClassLoader()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChooseCaptureMethod[] newArray(int i10) {
                return new ChooseCaptureMethod[i10];
            }
        }

        public /* synthetic */ ChooseCaptureMethod(AbstractC12187i3.SideIdPart sideIdPart, List list, List list2, int i10, String str, InterfaceC12168f interfaceC12168f, boolean z10, AbstractC12189j0 abstractC12189j0, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? new AbstractC12187i3.SideIdPart(IdConfig.e.Front) : sideIdPart, (i11 & 2) != 0 ? C7220p.m30215k() : list, list2, i10, str, interfaceC12168f, (i11 & 64) != 0 ? false : z10, abstractC12189j0, (i11 & Barcode.FORMAT_QR_CODE) != 0 ? null : str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ ChooseCaptureMethod m47232H(ChooseCaptureMethod chooseCaptureMethod, AbstractC12187i3.SideIdPart sideIdPart, List list, List list2, int i10, String str, InterfaceC12168f interfaceC12168f, boolean z10, AbstractC12189j0 abstractC12189j0, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                sideIdPart = chooseCaptureMethod.currentPart;
            }
            if ((i11 & 2) != 0) {
                list = chooseCaptureMethod.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                list2 = chooseCaptureMethod.parts;
            }
            if ((i11 & 8) != 0) {
                i10 = chooseCaptureMethod.partIndex;
            }
            if ((i11 & 16) != 0) {
                str = chooseCaptureMethod.countryCode;
            }
            if ((i11 & 32) != 0) {
                interfaceC12168f = chooseCaptureMethod.captureConfig;
            }
            if ((i11 & 64) != 0) {
                z10 = chooseCaptureMethod.choosingDocumentToUpload;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                abstractC12189j0 = chooseCaptureMethod.backState;
            }
            if ((i11 & Barcode.FORMAT_QR_CODE) != 0) {
                str2 = chooseCaptureMethod.error;
            }
            AbstractC12189j0 abstractC12189j1 = abstractC12189j0;
            String str3 = str2;
            InterfaceC12168f interfaceC12168f2 = interfaceC12168f;
            boolean z11 = z10;
            String str4 = str;
            List list3 = list2;
            return chooseCaptureMethod.m47233G(sideIdPart, list, list3, i10, str4, interfaceC12168f2, z11, abstractC12189j1, str3);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final ChooseCaptureMethod m47233G(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int partIndex, @Nullable String countryCode, @NotNull InterfaceC12168f captureConfig, boolean choosingDocumentToUpload, @Nullable AbstractC12189j0 backState, @Nullable String error) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            return new ChooseCaptureMethod(currentPart, uploadingIds, parts, partIndex, countryCode, captureConfig, choosingDocumentToUpload, backState, error);
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public final InterfaceC12168f getCaptureConfig() {
            return this.captureConfig;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final boolean getChoosingDocumentToUpload() {
            return this.choosingDocumentToUpload;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: M, reason: from getter */
        public AbstractC12187i3.SideIdPart getCurrentPart() {
            return this.currentPart;
        }

        @Nullable
        /* JADX INFO: renamed from: N, reason: from getter */
        public final String getError() {
            return this.error;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChooseCaptureMethod)) {
                return false;
            }
            ChooseCaptureMethod chooseCaptureMethod = (ChooseCaptureMethod) other;
            return Intrinsics.m30301c(this.currentPart, chooseCaptureMethod.currentPart) && Intrinsics.m30301c(this.uploadingIds, chooseCaptureMethod.uploadingIds) && Intrinsics.m30301c(this.parts, chooseCaptureMethod.parts) && this.partIndex == chooseCaptureMethod.partIndex && Intrinsics.m30301c(this.countryCode, chooseCaptureMethod.countryCode) && Intrinsics.m30301c(this.captureConfig, chooseCaptureMethod.captureConfig) && this.choosingDocumentToUpload == chooseCaptureMethod.choosingDocumentToUpload && Intrinsics.m30301c(this.backState, chooseCaptureMethod.backState) && Intrinsics.m30301c(this.error, chooseCaptureMethod.error);
        }

        public int hashCode() {
            int iHashCode = ((((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.parts.hashCode()) * 31) + Integer.hashCode(this.partIndex)) * 31;
            String str = this.countryCode;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.captureConfig.hashCode()) * 31) + Boolean.hashCode(this.choosingDocumentToUpload)) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode3 = (iHashCode2 + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ChooseCaptureMethod(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", parts=" + this.parts + ", partIndex=" + this.partIndex + ", countryCode=" + this.countryCode + ", captureConfig=" + this.captureConfig + ", choosingDocumentToUpload=" + this.choosingDocumentToUpload + ", backState=" + this.backState + ", error=" + this.error + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.currentPart.writeToParcel(dest, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeInt(this.partIndex);
            dest.writeString(this.countryCode);
            dest.writeParcelable(this.captureConfig, flags);
            dest.writeInt(this.choosingDocumentToUpload ? 1 : 0);
            dest.writeParcelable(this.backState, flags);
            dest.writeString(this.error);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ChooseCaptureMethod(@NotNull AbstractC12187i3.SideIdPart currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable String str, @NotNull InterfaceC12168f captureConfig, boolean z10, @Nullable AbstractC12189j0 abstractC12189j0, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(captureConfig, "captureConfig");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.partIndex = i10;
            this.countryCode = str;
            this.captureConfig = captureConfig;
            this.choosingDocumentToUpload = z10;
            this.backState = abstractC12189j0;
            this.error = str2;
        }
    }

    /* JADX INFO: renamed from: vo.j0$h, reason: from toString */
    @Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\n\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b;\u0010\u001b¨\u0006<"}, m29992d2 = {"Lvo/j0$h;", "Lvo/j0;", "Lvo/i3;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "parts", "backState", BuildConfig.FLAVOR, "partIndex", BuildConfig.FLAVOR, "countryCode", "Lvo/d3;", "selectedId", "error", "<init>", "(Lvo/i3;Ljava/util/List;Ljava/util/List;Lvo/j0;ILjava/lang/String;Lvo/d3;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3;", "y", "()Lvo/i3;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "Lvo/j0;", "w", "()Lvo/j0;", "f", "I", "B", "g", "Ljava/lang/String;", "x", "h", "Lvo/d3;", "getSelectedId", "()Lvo/d3;", "i", "getError", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class RestartStep extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<RestartStep> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3 currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final IdConfig selectedId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String error;

        /* JADX INFO: renamed from: vo.j0$h$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<RestartStep> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RestartStep createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) parcel.readParcelable(RestartStep.class.getClassLoader());
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(RestartStep.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(RestartStep.class.getClassLoader()));
                }
                return new RestartStep(abstractC12187i3, arrayList, arrayList2, (AbstractC12189j0) parcel.readParcelable(RestartStep.class.getClassLoader()), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : IdConfig.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RestartStep[] newArray(int i10) {
                return new RestartStep[i10];
            }
        }

        public /* synthetic */ RestartStep(AbstractC12187i3 abstractC12187i3, List list, List list2, AbstractC12189j0 abstractC12189j0, int i10, String str, IdConfig idConfig, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? new AbstractC12187i3.SideIdPart(IdConfig.e.Front) : abstractC12187i3, (i11 & 2) != 0 ? C7220p.m30215k() : list, (i11 & 4) != 0 ? C7220p.m30215k() : list2, (i11 & 8) != 0 ? null : abstractC12189j0, (i11 & 16) != 0 ? -1 : i10, str, (i11 & 64) != 0 ? null : idConfig, (i11 & Barcode.FORMAT_ITF) != 0 ? null : str2);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestartStep)) {
                return false;
            }
            RestartStep restartStep = (RestartStep) other;
            return Intrinsics.m30301c(this.currentPart, restartStep.currentPart) && Intrinsics.m30301c(this.uploadingIds, restartStep.uploadingIds) && Intrinsics.m30301c(this.parts, restartStep.parts) && Intrinsics.m30301c(this.backState, restartStep.backState) && this.partIndex == restartStep.partIndex && Intrinsics.m30301c(this.countryCode, restartStep.countryCode) && Intrinsics.m30301c(this.selectedId, restartStep.selectedId) && Intrinsics.m30301c(this.error, restartStep.error);
        }

        public int hashCode() {
            int iHashCode = ((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.parts.hashCode()) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (((iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31) + Integer.hashCode(this.partIndex)) * 31;
            String str = this.countryCode;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            IdConfig idConfig = this.selectedId;
            int iHashCode4 = (iHashCode3 + (idConfig == null ? 0 : idConfig.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RestartStep(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", parts=" + this.parts + ", backState=" + this.backState + ", partIndex=" + this.partIndex + ", countryCode=" + this.countryCode + ", selectedId=" + this.selectedId + ", error=" + this.error + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.currentPart, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeParcelable(this.backState, flags);
            dest.writeInt(this.partIndex);
            dest.writeString(this.countryCode);
            IdConfig idConfig = this.selectedId;
            if (idConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                idConfig.writeToParcel(dest, flags);
            }
            dest.writeString(this.error);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: y, reason: from getter */
        public AbstractC12187i3 getCurrentPart() {
            return this.currentPart;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RestartStep(@NotNull AbstractC12187i3 currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, @Nullable AbstractC12189j0 abstractC12189j0, int i10, @Nullable String str, @Nullable IdConfig idConfig, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.backState = abstractC12189j0;
            this.partIndex = i10;
            this.countryCode = str;
            this.selectedId = idConfig;
            this.error = str2;
        }
    }

    /* JADX INFO: renamed from: vo.j0$l, reason: from toString */
    @Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019Jt\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\n\u001a\u00020\t8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u0010\u001d¨\u0006>"}, m29992d2 = {"Lvo/j0$l;", "Lvo/j0;", "Lvo/i3;", "currentPart", BuildConfig.FLAVOR, "Lvo/n;", "uploadingIds", "parts", "backState", BuildConfig.FLAVOR, "partIndex", BuildConfig.FLAVOR, "countryCode", "Lvo/d3;", "selectedId", "error", "<init>", "(Lvo/i3;Ljava/util/List;Ljava/util/List;Lvo/j0;ILjava/lang/String;Lvo/d3;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "G", "(Lvo/i3;Ljava/util/List;Ljava/util/List;Lvo/j0;ILjava/lang/String;Lvo/d3;Ljava/lang/String;)Lvo/j0$l;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "b", "Lvo/i3;", "y", "()Lvo/i3;", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", "d", "C", "e", "Lvo/j0;", "w", "()Lvo/j0;", "f", "I", "B", "g", "Ljava/lang/String;", "x", "h", "Lvo/d3;", "getSelectedId", "()Lvo/d3;", "i", "J", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ShowInstructions extends AbstractC12189j0 {

        @NotNull
        public static final Parcelable.Creator<ShowInstructions> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC12187i3 currentPart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC12208n> uploadingIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AbstractC12187i3> parts;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final AbstractC12189j0 backState;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int partIndex;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final IdConfig selectedId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String error;

        /* JADX INFO: renamed from: vo.j0$l$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<ShowInstructions> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ShowInstructions createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) parcel.readParcelable(ShowInstructions.class.getClassLoader());
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(ShowInstructions.class.getClassLoader()));
                }
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(parcel.readParcelable(ShowInstructions.class.getClassLoader()));
                }
                return new ShowInstructions(abstractC12187i3, arrayList, arrayList2, (AbstractC12189j0) parcel.readParcelable(ShowInstructions.class.getClassLoader()), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : IdConfig.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ShowInstructions[] newArray(int i10) {
                return new ShowInstructions[i10];
            }
        }

        public /* synthetic */ ShowInstructions(AbstractC12187i3 abstractC12187i3, List list, List list2, AbstractC12189j0 abstractC12189j0, int i10, String str, IdConfig idConfig, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? new AbstractC12187i3.SideIdPart(IdConfig.e.Front) : abstractC12187i3, (i11 & 2) != 0 ? C7220p.m30215k() : list, (i11 & 4) != 0 ? C7220p.m30215k() : list2, (i11 & 8) != 0 ? null : abstractC12189j0, (i11 & 16) != 0 ? -1 : i10, str, (i11 & 64) != 0 ? null : idConfig, (i11 & Barcode.FORMAT_ITF) != 0 ? null : str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static /* synthetic */ ShowInstructions m47289H(ShowInstructions showInstructions, AbstractC12187i3 abstractC12187i3, List list, List list2, AbstractC12189j0 abstractC12189j0, int i10, String str, IdConfig idConfig, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                abstractC12187i3 = showInstructions.currentPart;
            }
            if ((i11 & 2) != 0) {
                list = showInstructions.uploadingIds;
            }
            if ((i11 & 4) != 0) {
                list2 = showInstructions.parts;
            }
            if ((i11 & 8) != 0) {
                abstractC12189j0 = showInstructions.backState;
            }
            if ((i11 & 16) != 0) {
                i10 = showInstructions.partIndex;
            }
            if ((i11 & 32) != 0) {
                str = showInstructions.countryCode;
            }
            if ((i11 & 64) != 0) {
                idConfig = showInstructions.selectedId;
            }
            if ((i11 & Barcode.FORMAT_ITF) != 0) {
                str2 = showInstructions.error;
            }
            IdConfig idConfig2 = idConfig;
            String str3 = str2;
            int i12 = i10;
            String str4 = str;
            return showInstructions.m47290G(abstractC12187i3, list, list2, abstractC12189j0, i12, str4, idConfig2, str3);
        }

        @Override // p509vo.AbstractC12189j0
        /* JADX INFO: renamed from: B, reason: from getter */
        public int getPartIndex() {
            return this.partIndex;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: C */
        public List<AbstractC12187i3> mo47208C() {
            return this.parts;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: D */
        public List<InterfaceC12208n> mo47209D() {
            return this.uploadingIds;
        }

        @NotNull
        /* JADX INFO: renamed from: G */
        public final ShowInstructions m47290G(@NotNull AbstractC12187i3 currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, @Nullable AbstractC12189j0 backState, int partIndex, @Nullable String countryCode, @Nullable IdConfig selectedId, @Nullable String error) {
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            return new ShowInstructions(currentPart, uploadingIds, parts, backState, partIndex, countryCode, selectedId, error);
        }

        @Nullable
        /* JADX INFO: renamed from: J, reason: from getter */
        public final String getError() {
            return this.error;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowInstructions)) {
                return false;
            }
            ShowInstructions showInstructions = (ShowInstructions) other;
            return Intrinsics.m30301c(this.currentPart, showInstructions.currentPart) && Intrinsics.m30301c(this.uploadingIds, showInstructions.uploadingIds) && Intrinsics.m30301c(this.parts, showInstructions.parts) && Intrinsics.m30301c(this.backState, showInstructions.backState) && this.partIndex == showInstructions.partIndex && Intrinsics.m30301c(this.countryCode, showInstructions.countryCode) && Intrinsics.m30301c(this.selectedId, showInstructions.selectedId) && Intrinsics.m30301c(this.error, showInstructions.error);
        }

        public int hashCode() {
            int iHashCode = ((((this.currentPart.hashCode() * 31) + this.uploadingIds.hashCode()) * 31) + this.parts.hashCode()) * 31;
            AbstractC12189j0 abstractC12189j0 = this.backState;
            int iHashCode2 = (((iHashCode + (abstractC12189j0 == null ? 0 : abstractC12189j0.hashCode())) * 31) + Integer.hashCode(this.partIndex)) * 31;
            String str = this.countryCode;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            IdConfig idConfig = this.selectedId;
            int iHashCode4 = (iHashCode3 + (idConfig == null ? 0 : idConfig.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ShowInstructions(currentPart=" + this.currentPart + ", uploadingIds=" + this.uploadingIds + ", parts=" + this.parts + ", backState=" + this.backState + ", partIndex=" + this.partIndex + ", countryCode=" + this.countryCode + ", selectedId=" + this.selectedId + ", error=" + this.error + ")";
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public AbstractC12189j0 getBackState() {
            return this.backState;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.currentPart, flags);
            List<InterfaceC12208n> list = this.uploadingIds;
            dest.writeInt(list.size());
            Iterator<InterfaceC12208n> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            List<AbstractC12187i3> list2 = this.parts;
            dest.writeInt(list2.size());
            Iterator<AbstractC12187i3> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
            dest.writeParcelable(this.backState, flags);
            dest.writeInt(this.partIndex);
            dest.writeString(this.countryCode);
            IdConfig idConfig = this.selectedId;
            if (idConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                idConfig.writeToParcel(dest, flags);
            }
            dest.writeString(this.error);
        }

        @Override // p509vo.AbstractC12189j0
        @Nullable
        /* JADX INFO: renamed from: x, reason: from getter */
        public String getCountryCode() {
            return this.countryCode;
        }

        @Override // p509vo.AbstractC12189j0
        @NotNull
        /* JADX INFO: renamed from: y, reason: from getter */
        public AbstractC12187i3 getCurrentPart() {
            return this.currentPart;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowInstructions(@NotNull AbstractC12187i3 currentPart, @NotNull List<? extends InterfaceC12208n> uploadingIds, @NotNull List<? extends AbstractC12187i3> parts, @Nullable AbstractC12189j0 abstractC12189j0, int i10, @Nullable String str, @Nullable IdConfig idConfig, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(currentPart, "currentPart");
            Intrinsics.checkNotNullParameter(uploadingIds, "uploadingIds");
            Intrinsics.checkNotNullParameter(parts, "parts");
            this.currentPart = currentPart;
            this.uploadingIds = uploadingIds;
            this.parts = parts;
            this.backState = abstractC12189j0;
            this.partIndex = i10;
            this.countryCode = str;
            this.selectedId = idConfig;
            this.error = str2;
        }
    }
}
