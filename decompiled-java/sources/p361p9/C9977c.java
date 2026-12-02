package p361p9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: p9.c */
/* JADX INFO: loaded from: classes.dex */
public class C9977c {
    /* JADX INFO: renamed from: A */
    public static void m39908A(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    /* JADX INFO: renamed from: B */
    public static int m39909B(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: C */
    public static void m39910C(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: D */
    public static void m39911D(Parcel parcel, Parcelable parcelable, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* JADX INFO: renamed from: a */
    public static int m39912a(@NonNull Parcel parcel) {
        return m39909B(parcel, 20293);
    }

    /* JADX INFO: renamed from: b */
    public static void m39913b(@NonNull Parcel parcel, int i10) {
        m39910C(parcel, i10);
    }

    /* JADX INFO: renamed from: c */
    public static void m39914c(@NonNull Parcel parcel, int i10, boolean z10) {
        m39908A(parcel, i10, 4);
        parcel.writeInt(z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: d */
    public static void m39915d(@NonNull Parcel parcel, int i10, @NonNull boolean[] zArr, boolean z10) {
        if (zArr == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeBooleanArray(zArr);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m39916e(@NonNull Parcel parcel, int i10, @NonNull Boolean bool, boolean z10) {
        if (bool != null) {
            m39908A(parcel, i10, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z10) {
            m39908A(parcel, i10, 0);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m39917f(@NonNull Parcel parcel, int i10, @NonNull Bundle bundle, boolean z10) {
        if (bundle == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeBundle(bundle);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m39918g(@NonNull Parcel parcel, int i10, @NonNull byte[] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeByteArray(bArr);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m39919h(@NonNull Parcel parcel, int i10, @NonNull byte[][] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
                return;
            }
            return;
        }
        int iM39909B = m39909B(parcel, i10);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        m39910C(parcel, iM39909B);
    }

    /* JADX INFO: renamed from: i */
    public static void m39920i(@NonNull Parcel parcel, int i10, double d10) {
        m39908A(parcel, i10, 8);
        parcel.writeDouble(d10);
    }

    /* JADX INFO: renamed from: j */
    public static void m39921j(@NonNull Parcel parcel, int i10, @NonNull Double d10, boolean z10) {
        if (d10 != null) {
            m39908A(parcel, i10, 8);
            parcel.writeDouble(d10.doubleValue());
        } else if (z10) {
            m39908A(parcel, i10, 0);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m39922k(@NonNull Parcel parcel, int i10, float f10) {
        m39908A(parcel, i10, 4);
        parcel.writeFloat(f10);
    }

    /* JADX INFO: renamed from: l */
    public static void m39923l(@NonNull Parcel parcel, int i10, @NonNull Float f10, boolean z10) {
        if (f10 != null) {
            m39908A(parcel, i10, 4);
            parcel.writeFloat(f10.floatValue());
        } else if (z10) {
            m39908A(parcel, i10, 0);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m39924m(@NonNull Parcel parcel, int i10, @NonNull IBinder iBinder, boolean z10) {
        if (iBinder == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeStrongBinder(iBinder);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m39925n(@NonNull Parcel parcel, int i10, int i11) {
        m39908A(parcel, i10, 4);
        parcel.writeInt(i11);
    }

    /* JADX INFO: renamed from: o */
    public static void m39926o(@NonNull Parcel parcel, int i10, @NonNull int[] iArr, boolean z10) {
        if (iArr == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeIntArray(iArr);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m39927p(@NonNull Parcel parcel, int i10, @NonNull List<Integer> list, boolean z10) {
        if (list == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
                return;
            }
            return;
        }
        int iM39909B = m39909B(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(list.get(i11).intValue());
        }
        m39910C(parcel, iM39909B);
    }

    /* JADX INFO: renamed from: q */
    public static void m39928q(@NonNull Parcel parcel, int i10, @NonNull Integer num, boolean z10) {
        if (num != null) {
            m39908A(parcel, i10, 4);
            parcel.writeInt(num.intValue());
        } else if (z10) {
            m39908A(parcel, i10, 0);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m39929r(@NonNull Parcel parcel, int i10, long j10) {
        m39908A(parcel, i10, 8);
        parcel.writeLong(j10);
    }

    /* JADX INFO: renamed from: s */
    public static void m39930s(@NonNull Parcel parcel, int i10, @NonNull Long l10, boolean z10) {
        if (l10 != null) {
            m39908A(parcel, i10, 8);
            parcel.writeLong(l10.longValue());
        } else if (z10) {
            m39908A(parcel, i10, 0);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m39931t(@NonNull Parcel parcel, int i10, @NonNull Parcelable parcelable, int i11, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcelable.writeToParcel(parcel, i11);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m39932u(@NonNull Parcel parcel, int i10, short s8) {
        m39908A(parcel, i10, 4);
        parcel.writeInt(s8);
    }

    /* JADX INFO: renamed from: v */
    public static void m39933v(@NonNull Parcel parcel, int i10, @NonNull String str, boolean z10) {
        if (str == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeString(str);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m39934w(@NonNull Parcel parcel, int i10, @NonNull String[] strArr, boolean z10) {
        if (strArr == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeStringArray(strArr);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m39935x(@NonNull Parcel parcel, int i10, @NonNull List<String> list, boolean z10) {
        if (list == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
            }
        } else {
            int iM39909B = m39909B(parcel, i10);
            parcel.writeStringList(list);
            m39910C(parcel, iM39909B);
        }
    }

    /* JADX INFO: renamed from: y */
    public static <T extends Parcelable> void m39936y(@NonNull Parcel parcel, int i10, @NonNull T[] tArr, int i11, boolean z10) {
        if (tArr == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
                return;
            }
            return;
        }
        int iM39909B = m39909B(parcel, i10);
        parcel.writeInt(tArr.length);
        for (T t8 : tArr) {
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                m39911D(parcel, t8, i11);
            }
        }
        m39910C(parcel, iM39909B);
    }

    /* JADX INFO: renamed from: z */
    public static <T extends Parcelable> void m39937z(@NonNull Parcel parcel, int i10, @NonNull List<T> list, boolean z10) {
        if (list == null) {
            if (z10) {
                m39908A(parcel, i10, 0);
                return;
            }
            return;
        }
        int iM39909B = m39909B(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            T t8 = list.get(i11);
            if (t8 == null) {
                parcel.writeInt(0);
            } else {
                m39911D(parcel, t8, 0);
            }
        }
        m39910C(parcel, iM39909B);
    }
}
