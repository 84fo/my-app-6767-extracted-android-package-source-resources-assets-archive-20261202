package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: ob.jf */
/* JADX INFO: loaded from: classes.dex */
public final class C9371jf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        int iM39904w = 0;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        long jM39906y = 0;
        long jM39906y2 = 0;
        long jM39906y3 = 0;
        long jM39906y4 = 0;
        long jM39906y5 = 0;
        long jM39906y6 = 0;
        long jM39906y7 = 0;
        String strM39889h = BuildConfig.FLAVOR;
        String strM39889h2 = strM39889h;
        String strM39889h3 = strM39889h2;
        String strM39889h4 = strM39889h3;
        String strM39889h5 = null;
        String strM39889h6 = null;
        String strM39889h7 = null;
        String strM39889h8 = null;
        String strM39889h9 = null;
        String strM39889h10 = null;
        Boolean boolM39897p = null;
        ArrayList<String> arrayListM39891j = null;
        String strM39889h11 = null;
        String strM39889h12 = null;
        int iM39904w4 = 100;
        boolean zM39896o4 = true;
        boolean zM39896o5 = true;
        long jM39906y8 = -2147483648L;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h8 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 7:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h9 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    zM39896o4 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 10:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 11:
                    jM39906y8 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 12:
                    strM39889h10 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 13:
                case 17:
                case 19:
                case 20:
                case 24:
                case 33:
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
                case 14:
                    jM39906y3 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 15:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 16:
                    zM39896o5 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 21:
                    boolM39897p = C9976b.m39897p(parcel, iM39902u);
                    break;
                case 22:
                    jM39906y4 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 23:
                    arrayListM39891j = C9976b.m39891j(parcel, iM39902u);
                    break;
                case 25:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 26:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 27:
                    strM39889h11 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 28:
                    zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 29:
                    jM39906y5 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    iM39904w4 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 31:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 34:
                    jM39906y6 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    strM39889h12 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 36:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 37:
                    jM39906y7 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 38:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9338hf(strM39889h5, strM39889h6, strM39889h7, strM39889h8, jM39906y, jM39906y2, strM39889h9, zM39896o4, zM39896o, jM39906y8, strM39889h10, jM39906y3, iM39904w, zM39896o5, zM39896o2, boolM39897p, jM39906y4, arrayListM39891j, strM39889h, strM39889h2, strM39889h11, zM39896o3, jM39906y5, iM39904w4, strM39889h3, iM39904w2, jM39906y6, strM39889h12, strM39889h4, jM39906y7, iM39904w3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9338hf[i10];
    }
}
