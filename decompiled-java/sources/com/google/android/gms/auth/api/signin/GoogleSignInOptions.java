package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p071d9.C3605f;
import p071d9.C3607h;
import p099e9.C4100a;
import p099e9.C4101b;
import p268l9.C7480a;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractC9975a implements C7480a.d, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: q */
    @NonNull
    public static final GoogleSignInOptions f7931q;

    /* JADX INFO: renamed from: r */
    @NonNull
    public static final GoogleSignInOptions f7932r;

    /* JADX INFO: renamed from: s */
    @NonNull
    public static final Scope f7933s = new Scope("profile");

    /* JADX INFO: renamed from: t */
    @NonNull
    public static final Scope f7934t = new Scope("email");

    /* JADX INFO: renamed from: u */
    @NonNull
    public static final Scope f7935u = new Scope("openid");

    /* JADX INFO: renamed from: v */
    @NonNull
    public static final Scope f7936v;

    /* JADX INFO: renamed from: w */
    @NonNull
    public static final Scope f7937w;

    /* JADX INFO: renamed from: x */
    public static final Comparator f7938x;

    /* JADX INFO: renamed from: f */
    public final int f7939f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f7940g;

    /* JADX INFO: renamed from: h */
    public Account f7941h;

    /* JADX INFO: renamed from: i */
    public boolean f7942i;

    /* JADX INFO: renamed from: j */
    public final boolean f7943j;

    /* JADX INFO: renamed from: k */
    public final boolean f7944k;

    /* JADX INFO: renamed from: l */
    public String f7945l;

    /* JADX INFO: renamed from: m */
    public String f7946m;

    /* JADX INFO: renamed from: n */
    public ArrayList f7947n;

    /* JADX INFO: renamed from: o */
    public String f7948o;

    /* JADX INFO: renamed from: p */
    public Map f7949p;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f7936v = scope;
        f7937w = new Scope("https://www.googleapis.com/auth/games");
        C1803a c1803a = new C1803a();
        c1803a.m9729b();
        c1803a.m9730c();
        f7931q = c1803a.m9728a();
        C1803a c1803a2 = new C1803a();
        c1803a2.m9731d(scope, new Scope[0]);
        f7932r = c1803a2.m9728a();
        CREATOR = new C3607h();
        f7938x = new C3605f();
    }

    /* JADX INFO: renamed from: I3 */
    public static GoogleSignInOptions m9708I3(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    /* JADX INFO: renamed from: T3 */
    public static Map m9718T3(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4100a c4100a = (C4100a) it.next();
                map.put(Integer.valueOf(c4100a.getType()), c4100a);
            }
        }
        return map;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public ArrayList<C4100a> m9719A3() {
        return this.f7947n;
    }

    /* JADX INFO: renamed from: B3 */
    public String m9720B3() {
        return this.f7948o;
    }

    @NonNull
    /* JADX INFO: renamed from: C3 */
    public ArrayList<Scope> m9721C3() {
        return new ArrayList<>(this.f7940g);
    }

    /* JADX INFO: renamed from: D3 */
    public String m9722D3() {
        return this.f7945l;
    }

    /* JADX INFO: renamed from: E3 */
    public boolean m9723E3() {
        return this.f7944k;
    }

    /* JADX INFO: renamed from: F3 */
    public boolean m9724F3() {
        return this.f7942i;
    }

    /* JADX INFO: renamed from: G3 */
    public boolean m9725G3() {
        return this.f7943j;
    }

    /* JADX INFO: renamed from: K2 */
    public Account m9726K2() {
        return this.f7941h;
    }

    @NonNull
    /* JADX INFO: renamed from: M3 */
    public final String m9727M3() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f7940g, f7938x);
            ArrayList arrayList = this.f7940g;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                jSONArray.put(((Scope) obj).m9743A3());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.f7941h;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f7942i);
            jSONObject.put("forceCodeForRefreshToken", this.f7944k);
            jSONObject.put("serverAuthRequested", this.f7943j);
            if (!TextUtils.isEmpty(this.f7945l)) {
                jSONObject.put("serverClientId", this.f7945l);
            }
            if (!TextUtils.isEmpty(this.f7946m)) {
                jSONObject.put("hostedDomain", this.f7946m);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.f7947n.isEmpty() && googleSignInOptions.f7947n.isEmpty() && this.f7940g.size() == googleSignInOptions.m9721C3().size() && this.f7940g.containsAll(googleSignInOptions.m9721C3())) {
                Account account = this.f7941h;
                if (account == null) {
                    if (googleSignInOptions.m9726K2() == null) {
                        if (TextUtils.isEmpty(this.f7945l)) {
                            if (TextUtils.isEmpty(googleSignInOptions.m9722D3())) {
                                if (this.f7944k != googleSignInOptions.m9723E3() && this.f7942i == googleSignInOptions.m9724F3() && this.f7943j == googleSignInOptions.m9725G3() && TextUtils.equals(this.f7948o, googleSignInOptions.m9720B3())) {
                                    return true;
                                }
                            }
                        } else if (!this.f7945l.equals(googleSignInOptions.m9722D3())) {
                            if (this.f7944k != googleSignInOptions.m9723E3()) {
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.m9726K2())) {
                    if (TextUtils.isEmpty(this.f7945l)) {
                        if (TextUtils.isEmpty(googleSignInOptions.m9722D3())) {
                            if (this.f7944k != googleSignInOptions.m9723E3()) {
                            }
                        }
                    } else if (!this.f7945l.equals(googleSignInOptions.m9722D3())) {
                        if (this.f7944k != googleSignInOptions.m9723E3()) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f7940g;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).m9743A3());
        }
        Collections.sort(arrayList);
        C4101b c4101b = new C4101b();
        c4101b.m20466a(arrayList);
        c4101b.m20466a(this.f7941h);
        c4101b.m20466a(this.f7945l);
        c4101b.m20468c(this.f7944k);
        c4101b.m20468c(this.f7942i);
        c4101b.m20468c(this.f7943j);
        c4101b.m20466a(this.f7948o);
        return c4101b.m20467b();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f7939f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39937z(parcel, 2, m9721C3(), false);
        C9977c.m39931t(parcel, 3, m9726K2(), i10, false);
        C9977c.m39914c(parcel, 4, m9724F3());
        C9977c.m39914c(parcel, 5, m9725G3());
        C9977c.m39914c(parcel, 6, m9723E3());
        C9977c.m39933v(parcel, 7, m9722D3(), false);
        C9977c.m39933v(parcel, 8, this.f7946m, false);
        C9977c.m39937z(parcel, 9, m9719A3(), false);
        C9977c.m39933v(parcel, 10, m9720B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    /* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.GoogleSignInOptions$a */
    public static final class C1803a {

        /* JADX INFO: renamed from: a */
        public Set f7950a;

        /* JADX INFO: renamed from: b */
        public boolean f7951b;

        /* JADX INFO: renamed from: c */
        public boolean f7952c;

        /* JADX INFO: renamed from: d */
        public boolean f7953d;

        /* JADX INFO: renamed from: e */
        public String f7954e;

        /* JADX INFO: renamed from: f */
        public Account f7955f;

        /* JADX INFO: renamed from: g */
        public String f7956g;

        /* JADX INFO: renamed from: h */
        public Map f7957h;

        /* JADX INFO: renamed from: i */
        public String f7958i;

        public C1803a() {
            this.f7950a = new HashSet();
            this.f7957h = new HashMap();
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public GoogleSignInOptions m9728a() {
            if (this.f7950a.contains(GoogleSignInOptions.f7937w)) {
                Set set = this.f7950a;
                Scope scope = GoogleSignInOptions.f7936v;
                if (set.contains(scope)) {
                    this.f7950a.remove(scope);
                }
            }
            if (this.f7953d && (this.f7955f == null || !this.f7950a.isEmpty())) {
                m9729b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f7950a), this.f7955f, this.f7953d, this.f7951b, this.f7952c, this.f7954e, this.f7956g, this.f7957h, this.f7958i);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public C1803a m9729b() {
            this.f7950a.add(GoogleSignInOptions.f7935u);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public C1803a m9730c() {
            this.f7950a.add(GoogleSignInOptions.f7933s);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public C1803a m9731d(@NonNull Scope scope, @NonNull Scope... scopeArr) {
            this.f7950a.add(scope);
            this.f7950a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public C1803a m9732e(@NonNull String str) {
            this.f7958i = str;
            return this;
        }

        public C1803a(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.f7950a = new HashSet();
            this.f7957h = new HashMap();
            C9177s.m37507l(googleSignInOptions);
            this.f7950a = new HashSet(googleSignInOptions.f7940g);
            this.f7951b = googleSignInOptions.f7943j;
            this.f7952c = googleSignInOptions.f7944k;
            this.f7953d = googleSignInOptions.f7942i;
            this.f7954e = googleSignInOptions.f7945l;
            this.f7955f = googleSignInOptions.f7941h;
            this.f7956g = googleSignInOptions.f7946m;
            this.f7957h = GoogleSignInOptions.m9718T3(googleSignInOptions.f7947n);
            this.f7958i = googleSignInOptions.f7948o;
        }
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, ArrayList arrayList2, String str3) {
        this(i10, arrayList, account, z10, z11, z12, str, str2, m9718T3(arrayList2), str3);
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, Map map, String str3) {
        this.f7939f = i10;
        this.f7940g = arrayList;
        this.f7941h = account;
        this.f7942i = z10;
        this.f7943j = z11;
        this.f7944k = z12;
        this.f7945l = str;
        this.f7946m = str2;
        this.f7947n = new ArrayList(map.values());
        this.f7949p = map;
        this.f7948o = str3;
    }
}
