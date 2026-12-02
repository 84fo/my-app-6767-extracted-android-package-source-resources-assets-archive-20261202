package p554x8;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.firebase.appindexing.internal.Thing;
import java.util.Arrays;
import nf.C8678j;
import p329o9.C9177s;
import p525w8.C12515f;
import p525w8.InterfaceC12516g;
import p527wa.C12556r0;
import p554x8.AbstractC12808a;

/* JADX INFO: renamed from: x8.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12808a<T extends AbstractC12808a<?>> {

    /* JADX INFO: renamed from: a */
    public final Bundle f47037a;

    /* JADX INFO: renamed from: b */
    public final String f47038b;

    /* JADX INFO: renamed from: c */
    public C8678j f47039c;

    /* JADX INFO: renamed from: d */
    public String f47040d;

    public AbstractC12808a(@NonNull String str) {
        C9177s.m37507l(str);
        C9177s.m37501f(str);
        this.f47037a = new Bundle();
        this.f47038b = str;
    }

    /* JADX INFO: renamed from: i */
    public static void m49072i(@NonNull Bundle bundle, @NonNull String str, @NonNull String... strArr) {
        C9177s.m37507l(str);
        C9177s.m37507l(strArr);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            C12556r0.m48112a("String array is empty and is ignored by put method.");
            return;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < Math.min(strArr2.length, 100); i11++) {
            String str2 = strArr2[i11];
            strArr2[i10] = str2;
            if (strArr2[i11] == null) {
                C12556r0.m48112a("String at " + i11 + " is null and is ignored by put method.");
            } else {
                int i12 = 20000;
                if (str2.length() > 20000) {
                    C12556r0.m48112a("String at " + i11 + " is too long, truncating string.");
                    String strSubstring = strArr2[i10];
                    if (strSubstring.length() > 20000) {
                        if (Character.isHighSurrogate(strSubstring.charAt(19999)) && Character.isLowSurrogate(strSubstring.charAt(20000))) {
                            i12 = 19999;
                        }
                        strSubstring = strSubstring.substring(0, i12);
                    }
                    strArr2[i10] = strSubstring;
                }
                i10++;
            }
        }
        if (i10 > 0) {
            bundle.putStringArray(str, (String[]) m49074k((String[]) Arrays.copyOf(strArr2, i10)));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m49073j(@NonNull Bundle bundle, @NonNull String str, @NonNull Thing... thingArr) {
        C9177s.m37507l(str);
        C9177s.m37507l(thingArr);
        if (thingArr.length <= 0) {
            C12556r0.m48112a("Thing array is empty and is ignored by put method.");
            return;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < thingArr.length; i11++) {
            thingArr[i10] = thingArr[i11];
            if (thingArr[i11] == null) {
                C12556r0.m48112a("Thing at " + i11 + " is null and is ignored by put method.");
            } else {
                i10++;
            }
        }
        if (i10 > 0) {
            bundle.putParcelableArray(str, (Parcelable[]) m49074k((Thing[]) Arrays.copyOf(thingArr, i10)));
        }
    }

    /* JADX INFO: renamed from: k */
    public static Object[] m49074k(Object[] objArr) {
        if (objArr.length < 100) {
            return objArr;
        }
        C12556r0.m48112a("Input Array of elements is too big, cutting off.");
        return Arrays.copyOf(objArr, 100);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC12516g m49075a() {
        Bundle bundle = new Bundle(this.f47037a);
        C8678j c8678jM48082a = this.f47039c;
        if (c8678jM48082a == null) {
            c8678jM48082a = new C12515f().m48082a();
        }
        return new Thing(bundle, c8678jM48082a, this.f47040d, this.f47038b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: b */
    public T m49076b(@NonNull String str, @NonNull String... strArr) {
        m49072i(this.f47037a, str, strArr);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: c */
    public <S extends AbstractC12808a> T m49077c(@NonNull String str, @NonNull S... sArr) {
        C9177s.m37507l(str);
        C9177s.m37507l(sArr);
        int length = sArr.length;
        if (length <= 0) {
            C12556r0.m48112a("Builder array is empty and is ignored by put method.");
            return this;
        }
        Thing[] thingArr = new Thing[length];
        for (int i10 = 0; i10 < sArr.length; i10++) {
            S s8 = sArr[i10];
            if (s8 == null) {
                C12556r0.m48112a("Builder at " + i10 + " is null and is ignored by put method.");
            } else {
                thingArr[i10] = (Thing) s8.m49075a();
            }
        }
        m49073j(this.f47037a, str, thingArr);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final T m49078d(@NonNull String str) {
        C9177s.m37507l(str);
        return (T) m49076b("description", str);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public T m49079e(@NonNull String str) {
        C9177s.m37507l(str);
        return (T) m49076b("id", str);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final T m49080f(@NonNull String str) {
        C9177s.m37507l(str);
        return (T) m49076b("image", str);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final T m49081g(@NonNull String str) {
        C9177s.m37507l(str);
        return (T) m49076b("name", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: h */
    public final T m49082h(@NonNull String str) {
        C9177s.m37507l(str);
        this.f47040d = str;
        return this;
    }
}
