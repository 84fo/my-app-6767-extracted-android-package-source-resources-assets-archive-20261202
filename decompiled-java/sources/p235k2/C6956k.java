package p235k2;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import p207j2.C6718b;
import p207j2.C6719c;
import p207j2.C6720d;
import p207j2.C6722f;
import p261l2.C7418b;
import p261l2.C7420d;

/* JADX INFO: renamed from: k2.k */
/* JADX INFO: loaded from: classes.dex */
public class C6956k {

    /* JADX INFO: renamed from: k2.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Bundle f27418a;

        /* JADX INFO: renamed from: b */
        public IconCompat f27419b;

        /* JADX INFO: renamed from: c */
        public final C6965t[] f27420c;

        /* JADX INFO: renamed from: d */
        public final C6965t[] f27421d;

        /* JADX INFO: renamed from: e */
        public boolean f27422e;

        /* JADX INFO: renamed from: f */
        public boolean f27423f;

        /* JADX INFO: renamed from: g */
        public final int f27424g;

        /* JADX INFO: renamed from: h */
        public final boolean f27425h;

        /* JADX INFO: renamed from: i */
        @Deprecated
        public int f27426i;

        /* JADX INFO: renamed from: j */
        public CharSequence f27427j;

        /* JADX INFO: renamed from: k */
        public PendingIntent f27428k;

        /* JADX INFO: renamed from: l */
        public boolean f27429l;

        /* JADX INFO: renamed from: k2.k$a$a, reason: collision with other inner class name */
        public static final class C14120a {

            /* JADX INFO: renamed from: a */
            public final IconCompat f27430a;

            /* JADX INFO: renamed from: b */
            public final CharSequence f27431b;

            /* JADX INFO: renamed from: c */
            public final PendingIntent f27432c;

            /* JADX INFO: renamed from: d */
            public boolean f27433d;

            /* JADX INFO: renamed from: e */
            public final Bundle f27434e;

            /* JADX INFO: renamed from: f */
            public ArrayList<C6965t> f27435f;

            /* JADX INFO: renamed from: g */
            public int f27436g;

            /* JADX INFO: renamed from: h */
            public boolean f27437h;

            /* JADX INFO: renamed from: i */
            public boolean f27438i;

            /* JADX INFO: renamed from: j */
            public boolean f27439j;

            public C14120a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            /* JADX INFO: renamed from: a */
            public C14120a m29168a(C6965t c6965t) {
                if (this.f27435f == null) {
                    this.f27435f = new ArrayList<>();
                }
                if (c6965t != null) {
                    this.f27435f.add(c6965t);
                }
                return this;
            }

            /* JADX INFO: renamed from: b */
            public a m29169b() {
                m29170c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<C6965t> arrayList3 = this.f27435f;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size) {
                        C6965t c6965t = arrayList3.get(i10);
                        i10++;
                        C6965t c6965t2 = c6965t;
                        if (c6965t2.m29372k()) {
                            arrayList.add(c6965t2);
                        } else {
                            arrayList2.add(c6965t2);
                        }
                    }
                }
                return new a(this.f27430a, this.f27431b, this.f27432c, this.f27434e, arrayList2.isEmpty() ? null : (C6965t[]) arrayList2.toArray(new C6965t[arrayList2.size()]), arrayList.isEmpty() ? null : (C6965t[]) arrayList.toArray(new C6965t[arrayList.size()]), this.f27433d, this.f27436g, this.f27437h, this.f27438i, this.f27439j);
            }

            /* JADX INFO: renamed from: c */
            public final void m29170c() {
                if (this.f27438i && this.f27432c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            /* JADX INFO: renamed from: d */
            public C14120a m29171d(boolean z10) {
                this.f27433d = z10;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public C14120a m29172e(boolean z10) {
                this.f27439j = z10;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public C14120a m29173f(boolean z10) {
                this.f27437h = z10;
                return this;
            }

            public C14120a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.m1933e(null, BuildConfig.FLAVOR, i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            public C14120a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C6965t[] c6965tArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f27433d = true;
                this.f27437h = true;
                this.f27430a = iconCompat;
                this.f27431b = f.m29186f(charSequence);
                this.f27432c = pendingIntent;
                this.f27434e = bundle;
                this.f27435f = c6965tArr == null ? null : new ArrayList<>(Arrays.asList(c6965tArr));
                this.f27433d = z10;
                this.f27436g = i10;
                this.f27437h = z11;
                this.f27438i = z12;
                this.f27439j = z13;
            }
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.m1933e(null, BuildConfig.FLAVOR, i10) : null, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: a */
        public PendingIntent m29158a() {
            return this.f27428k;
        }

        /* JADX INFO: renamed from: b */
        public boolean m29159b() {
            return this.f27422e;
        }

        /* JADX INFO: renamed from: c */
        public Bundle m29160c() {
            return this.f27418a;
        }

        /* JADX INFO: renamed from: d */
        public IconCompat m29161d() {
            int i10;
            if (this.f27419b == null && (i10 = this.f27426i) != 0) {
                this.f27419b = IconCompat.m1933e(null, BuildConfig.FLAVOR, i10);
            }
            return this.f27419b;
        }

        /* JADX INFO: renamed from: e */
        public C6965t[] m29162e() {
            return this.f27420c;
        }

        /* JADX INFO: renamed from: f */
        public int m29163f() {
            return this.f27424g;
        }

        /* JADX INFO: renamed from: g */
        public boolean m29164g() {
            return this.f27423f;
        }

        /* JADX INFO: renamed from: h */
        public CharSequence m29165h() {
            return this.f27427j;
        }

        /* JADX INFO: renamed from: i */
        public boolean m29166i() {
            return this.f27429l;
        }

        /* JADX INFO: renamed from: j */
        public boolean m29167j() {
            return this.f27425h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C6965t[] c6965tArr, C6965t[] c6965tArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f27423f = true;
            this.f27419b = iconCompat;
            if (iconCompat != null && iconCompat.m1938i() == 2) {
                this.f27426i = iconCompat.m1936g();
            }
            this.f27427j = f.m29186f(charSequence);
            this.f27428k = pendingIntent;
            this.f27418a = bundle == null ? new Bundle() : bundle;
            this.f27420c = c6965tArr;
            this.f27421d = c6965tArr2;
            this.f27422e = z10;
            this.f27424g = i10;
            this.f27423f = z11;
            this.f27425h = z12;
            this.f27429l = z13;
        }
    }

    /* JADX INFO: renamed from: k2.k$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static String m29174a(Notification notification) {
            return notification.getGroup();
        }
    }

    /* JADX INFO: renamed from: k2.k$c */
    public static class c extends i {

        /* JADX INFO: renamed from: e */
        public IconCompat f27440e;

        /* JADX INFO: renamed from: f */
        public IconCompat f27441f;

        /* JADX INFO: renamed from: g */
        public boolean f27442g;

        /* JADX INFO: renamed from: h */
        public CharSequence f27443h;

        /* JADX INFO: renamed from: i */
        public boolean f27444i;

        /* JADX INFO: renamed from: k2.k$c$a */
        public static class a {
            /* JADX INFO: renamed from: a */
            public static void m29179a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: k2.k$c$b */
        public static class b {
            /* JADX INFO: renamed from: a */
            public static void m29180a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            /* JADX INFO: renamed from: b */
            public static void m29181b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            /* JADX INFO: renamed from: c */
            public static void m29182c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: b */
        public void mo29175b(InterfaceC6955j interfaceC6955j) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(interfaceC6955j.mo29153a()).setBigContentTitle(this.f27507b);
            IconCompat iconCompat = this.f27440e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    b.m29180a(bigContentTitle, this.f27440e.m1945p(interfaceC6955j instanceof C6957l ? ((C6957l) interfaceC6955j).m29260f() : null));
                } else if (iconCompat.m1938i() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f27440e.m1935f());
                }
            }
            if (this.f27442g) {
                if (this.f27441f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.m29179a(bigContentTitle, this.f27441f.m1945p(interfaceC6955j instanceof C6957l ? ((C6957l) interfaceC6955j).m29260f() : null));
                }
            }
            if (this.f27509d) {
                bigContentTitle.setSummaryText(this.f27508c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b.m29182c(bigContentTitle, this.f27444i);
                b.m29181b(bigContentTitle, this.f27443h);
            }
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: c */
        public String mo29176c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        /* JADX INFO: renamed from: h */
        public c m29177h(Bitmap bitmap) {
            this.f27441f = bitmap == null ? null : IconCompat.m1931c(bitmap);
            this.f27442g = true;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public c m29178i(Bitmap bitmap) {
            this.f27440e = bitmap == null ? null : IconCompat.m1931c(bitmap);
            return this;
        }
    }

    /* JADX INFO: renamed from: k2.k$d */
    public static class d extends i {

        /* JADX INFO: renamed from: e */
        public CharSequence f27445e;

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: a */
        public void mo29183a(Bundle bundle) {
            super.mo29183a(bundle);
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: b */
        public void mo29175b(InterfaceC6955j interfaceC6955j) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(interfaceC6955j.mo29153a()).setBigContentTitle(this.f27507b).bigText(this.f27445e);
            if (this.f27509d) {
                bigTextStyleBigText.setSummaryText(this.f27508c);
            }
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: c */
        public String mo29176c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* JADX INFO: renamed from: h */
        public d m29184h(CharSequence charSequence) {
            this.f27445e = f.m29186f(charSequence);
            return this;
        }
    }

    /* JADX INFO: renamed from: k2.k$e */
    public static final class e {
        /* JADX INFO: renamed from: a */
        public static Notification.BubbleMetadata m29185a(e eVar) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k2.k$g */
    public static class g extends i {

        /* JADX INFO: renamed from: e */
        public int f27495e;

        /* JADX INFO: renamed from: f */
        public C6963r f27496f;

        /* JADX INFO: renamed from: g */
        public PendingIntent f27497g;

        /* JADX INFO: renamed from: h */
        public PendingIntent f27498h;

        /* JADX INFO: renamed from: i */
        public PendingIntent f27499i;

        /* JADX INFO: renamed from: j */
        public boolean f27500j;

        /* JADX INFO: renamed from: k */
        public Integer f27501k;

        /* JADX INFO: renamed from: l */
        public Integer f27502l;

        /* JADX INFO: renamed from: m */
        public IconCompat f27503m;

        /* JADX INFO: renamed from: n */
        public CharSequence f27504n;

        /* JADX INFO: renamed from: k2.k$g$a */
        public static class a {
            /* JADX INFO: renamed from: a */
            public static Notification.Builder m29235a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            /* JADX INFO: renamed from: b */
            public static Notification.Builder m29236b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: renamed from: k2.k$g$b */
        public static class b {
            /* JADX INFO: renamed from: a */
            public static Parcelable m29237a(Icon icon) {
                return icon;
            }

            /* JADX INFO: renamed from: b */
            public static void m29238b(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: k2.k$g$c */
        public static class c {
            /* JADX INFO: renamed from: a */
            public static Notification.Builder m29239a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            /* JADX INFO: renamed from: b */
            public static Parcelable m29240b(Person person) {
                return person;
            }
        }

        /* JADX INFO: renamed from: k2.k$g$d */
        public static class d {
            /* JADX INFO: renamed from: a */
            public static Notification.CallStyle m29241a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            /* JADX INFO: renamed from: b */
            public static Notification.CallStyle m29242b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            /* JADX INFO: renamed from: c */
            public static Notification.CallStyle m29243c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            /* JADX INFO: renamed from: d */
            public static Notification.CallStyle m29244d(Notification.CallStyle callStyle, int i10) {
                return callStyle.setAnswerButtonColorHint(i10);
            }

            /* JADX INFO: renamed from: e */
            public static Notification.CallStyle m29245e(Notification.CallStyle callStyle, int i10) {
                return callStyle.setDeclineButtonColorHint(i10);
            }

            /* JADX INFO: renamed from: f */
            public static Notification.CallStyle m29246f(Notification.CallStyle callStyle, boolean z10) {
                return callStyle.setIsVideo(z10);
            }

            /* JADX INFO: renamed from: g */
            public static Notification.CallStyle m29247g(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            /* JADX INFO: renamed from: h */
            public static Notification.CallStyle m29248h(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        public g() {
        }

        /* JADX INFO: renamed from: h */
        public static g m29226h(C6963r c6963r, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "declineIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new g(1, c6963r, null, pendingIntent, pendingIntent2);
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: a */
        public void mo29183a(Bundle bundle) {
            super.mo29183a(bundle);
            bundle.putInt("android.callType", this.f27495e);
            bundle.putBoolean("android.callIsVideo", this.f27500j);
            C6963r c6963r = this.f27496f;
            if (c6963r != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", c.m29240b(c6963r.m29348i()));
                } else {
                    bundle.putParcelable("android.callPersonCompat", c6963r.m29349j());
                }
            }
            IconCompat iconCompat = this.f27503m;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.m29237a(iconCompat.m1945p(this.f27506a.f27469a)));
            }
            bundle.putCharSequence("android.verificationText", this.f27504n);
            bundle.putParcelable("android.answerIntent", this.f27497g);
            bundle.putParcelable("android.declineIntent", this.f27498h);
            bundle.putParcelable("android.hangUpIntent", this.f27499i);
            Integer num = this.f27501k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f27502l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: b */
        public void mo29175b(InterfaceC6955j interfaceC6955j) {
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequenceM29228j = null;
            callStyleM29241a = null;
            Notification.CallStyle callStyleM29241a = null;
            charSequenceM29228j = null;
            if (i10 < 31) {
                Notification.Builder builderMo29153a = interfaceC6955j.mo29153a();
                C6963r c6963r = this.f27496f;
                builderMo29153a.setContentTitle(c6963r != null ? c6963r.m29343d() : null);
                Bundle bundle = this.f27506a.f27450E;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceM29228j = this.f27506a.f27450E.getCharSequence("android.text");
                }
                if (charSequenceM29228j == null) {
                    charSequenceM29228j = m29228j();
                }
                builderMo29153a.setContentText(charSequenceM29228j);
                C6963r c6963r2 = this.f27496f;
                if (c6963r2 != null) {
                    if (c6963r2.m29341b() != null) {
                        b.m29238b(builderMo29153a, this.f27496f.m29341b().m1945p(this.f27506a.f27469a));
                    }
                    if (i10 >= 28) {
                        c.m29239a(builderMo29153a, this.f27496f.m29348i());
                    } else {
                        a.m29235a(builderMo29153a, this.f27496f.m29344e());
                    }
                }
                a.m29236b(builderMo29153a, "call");
                return;
            }
            int i11 = this.f27495e;
            if (i11 == 1) {
                callStyleM29241a = d.m29241a(this.f27496f.m29348i(), this.f27498h, this.f27497g);
            } else if (i11 == 2) {
                callStyleM29241a = d.m29242b(this.f27496f.m29348i(), this.f27499i);
            } else if (i11 == 3) {
                callStyleM29241a = d.m29243c(this.f27496f.m29348i(), this.f27499i, this.f27497g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f27495e));
            }
            if (callStyleM29241a != null) {
                callStyleM29241a.setBuilder(interfaceC6955j.mo29153a());
                Integer num = this.f27501k;
                if (num != null) {
                    d.m29244d(callStyleM29241a, num.intValue());
                }
                Integer num2 = this.f27502l;
                if (num2 != null) {
                    d.m29245e(callStyleM29241a, num2.intValue());
                }
                d.m29248h(callStyleM29241a, this.f27504n);
                IconCompat iconCompat = this.f27503m;
                if (iconCompat != null) {
                    d.m29247g(callStyleM29241a, iconCompat.m1945p(this.f27506a.f27469a));
                }
                d.m29246f(callStyleM29241a, this.f27500j);
            }
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: c */
        public String mo29176c() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        /* JADX INFO: renamed from: i */
        public ArrayList<a> m29227i() {
            a aVarM29232n = m29232n();
            a aVarM29231m = m29231m();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarM29232n);
            ArrayList<a> arrayList2 = this.f27506a.f27470b;
            int i10 = 2;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    a aVar = arrayList2.get(i11);
                    i11++;
                    a aVar2 = aVar;
                    if (aVar2.m29167j()) {
                        arrayList.add(aVar2);
                    } else if (!m29229k(aVar2)) {
                        arrayList.add(aVar2);
                        i10--;
                    }
                    if (aVarM29231m != null && i10 == 1) {
                        arrayList.add(aVarM29231m);
                        i10--;
                    }
                }
            }
            if (aVarM29231m != null && i10 >= 1) {
                arrayList.add(aVarM29231m);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: j */
        public final String m29228j() {
            int i10 = this.f27495e;
            if (i10 == 1) {
                return this.f27506a.f27469a.getResources().getString(C6722f.f25951e);
            }
            if (i10 == 2) {
                return this.f27506a.f27469a.getResources().getString(C6722f.f25952f);
            }
            if (i10 != 3) {
                return null;
            }
            return this.f27506a.f27469a.getResources().getString(C6722f.f25953g);
        }

        /* JADX INFO: renamed from: k */
        public final boolean m29229k(a aVar) {
            return aVar != null && aVar.m29160c().getBoolean("key_action_priority");
        }

        /* JADX INFO: renamed from: l */
        public final a m29230l(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(C7418b.m30983c(this.f27506a.f27469a, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f27506a.f27469a.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarM29169b = new a.C14120a(IconCompat.m1932d(this.f27506a.f27469a, i10), spannableStringBuilder, pendingIntent).m29169b();
            aVarM29169b.m29160c().putBoolean("key_action_priority", true);
            return aVarM29169b;
        }

        /* JADX INFO: renamed from: m */
        public final a m29231m() {
            int i10 = C6720d.f25898b;
            int i11 = C6720d.f25897a;
            PendingIntent pendingIntent = this.f27497g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z10 = this.f27500j;
            return m29230l(z10 ? i10 : i11, z10 ? C6722f.f25948b : C6722f.f25947a, this.f27501k, C6718b.f25893a, pendingIntent);
        }

        /* JADX INFO: renamed from: n */
        public final a m29232n() {
            int i10 = C6720d.f25899c;
            PendingIntent pendingIntent = this.f27498h;
            return pendingIntent == null ? m29230l(i10, C6722f.f25950d, this.f27502l, C6718b.f25894b, this.f27499i) : m29230l(i10, C6722f.f25949c, this.f27502l, C6718b.f25894b, pendingIntent);
        }

        /* JADX INFO: renamed from: o */
        public g m29233o(int i10) {
            this.f27501k = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public g m29234p(int i10) {
            this.f27502l = Integer.valueOf(i10);
            return this;
        }

        public g(int i10, C6963r c6963r, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) {
            if (c6963r == null || TextUtils.isEmpty(c6963r.m29343d())) {
                throw new IllegalArgumentException("person must have a non-empty a name");
            }
            this.f27495e = i10;
            this.f27496f = c6963r;
            this.f27497g = pendingIntent3;
            this.f27498h = pendingIntent2;
            this.f27499i = pendingIntent;
        }
    }

    /* JADX INFO: renamed from: k2.k$h */
    public static class h extends i {

        /* JADX INFO: renamed from: e */
        public ArrayList<CharSequence> f27505e = new ArrayList<>();

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: b */
        public void mo29175b(InterfaceC6955j interfaceC6955j) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(interfaceC6955j.mo29153a()).setBigContentTitle(this.f27507b);
            if (this.f27509d) {
                bigContentTitle.setSummaryText(this.f27508c);
            }
            ArrayList<CharSequence> arrayList = this.f27505e;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                CharSequence charSequence = arrayList.get(i10);
                i10++;
                bigContentTitle.addLine(charSequence);
            }
        }

        @Override // p235k2.C6956k.i
        /* JADX INFO: renamed from: c */
        public String mo29176c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        /* JADX INFO: renamed from: h */
        public h m29249h(CharSequence charSequence) {
            if (charSequence != null) {
                this.f27505e.add(f.m29186f(charSequence));
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public h m29250i(CharSequence charSequence) {
            this.f27507b = f.m29186f(charSequence);
            return this;
        }
    }

    /* JADX INFO: renamed from: k2.k$i */
    public static abstract class i {

        /* JADX INFO: renamed from: a */
        public f f27506a;

        /* JADX INFO: renamed from: b */
        public CharSequence f27507b;

        /* JADX INFO: renamed from: c */
        public CharSequence f27508c;

        /* JADX INFO: renamed from: d */
        public boolean f27509d = false;

        /* JADX INFO: renamed from: a */
        public void mo29183a(Bundle bundle) {
            if (this.f27509d) {
                bundle.putCharSequence("android.summaryText", this.f27508c);
            }
            CharSequence charSequence = this.f27507b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo29176c = mo29176c();
            if (strMo29176c != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo29176c);
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo29175b(InterfaceC6955j interfaceC6955j);

        /* JADX INFO: renamed from: c */
        public abstract String mo29176c();

        /* JADX INFO: renamed from: d */
        public RemoteViews m29251d(InterfaceC6955j interfaceC6955j) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public RemoteViews m29252e(InterfaceC6955j interfaceC6955j) {
            return null;
        }

        /* JADX INFO: renamed from: f */
        public RemoteViews m29253f(InterfaceC6955j interfaceC6955j) {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public void m29254g(f fVar) {
            if (this.f27506a != fVar) {
                this.f27506a = fVar;
                if (fVar != null) {
                    fVar.m29191E(this);
                }
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Bundle m29154a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: renamed from: b */
    public static String m29155b(Notification notification) {
        return b.m29174a(notification);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m29156c(Notification notification) {
        return (notification.flags & Barcode.FORMAT_UPC_A) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m29157d(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C6719c.f25896b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C6719c.f25895a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    /* JADX INFO: renamed from: k2.k$f */
    public static class f {

        /* JADX INFO: renamed from: A */
        public boolean f27446A;

        /* JADX INFO: renamed from: B */
        public boolean f27447B;

        /* JADX INFO: renamed from: C */
        public boolean f27448C;

        /* JADX INFO: renamed from: D */
        public String f27449D;

        /* JADX INFO: renamed from: E */
        public Bundle f27450E;

        /* JADX INFO: renamed from: F */
        public int f27451F;

        /* JADX INFO: renamed from: G */
        public int f27452G;

        /* JADX INFO: renamed from: H */
        public Notification f27453H;

        /* JADX INFO: renamed from: I */
        public RemoteViews f27454I;

        /* JADX INFO: renamed from: J */
        public RemoteViews f27455J;

        /* JADX INFO: renamed from: K */
        public RemoteViews f27456K;

        /* JADX INFO: renamed from: L */
        public String f27457L;

        /* JADX INFO: renamed from: M */
        public int f27458M;

        /* JADX INFO: renamed from: N */
        public String f27459N;

        /* JADX INFO: renamed from: O */
        public C7420d f27460O;

        /* JADX INFO: renamed from: P */
        public long f27461P;

        /* JADX INFO: renamed from: Q */
        public int f27462Q;

        /* JADX INFO: renamed from: R */
        public int f27463R;

        /* JADX INFO: renamed from: S */
        public boolean f27464S;

        /* JADX INFO: renamed from: T */
        public Notification f27465T;

        /* JADX INFO: renamed from: U */
        public boolean f27466U;

        /* JADX INFO: renamed from: V */
        public Object f27467V;

        /* JADX INFO: renamed from: W */
        @Deprecated
        public ArrayList<String> f27468W;

        /* JADX INFO: renamed from: a */
        public Context f27469a;

        /* JADX INFO: renamed from: b */
        public ArrayList<a> f27470b;

        /* JADX INFO: renamed from: c */
        public ArrayList<C6963r> f27471c;

        /* JADX INFO: renamed from: d */
        public ArrayList<a> f27472d;

        /* JADX INFO: renamed from: e */
        public CharSequence f27473e;

        /* JADX INFO: renamed from: f */
        public CharSequence f27474f;

        /* JADX INFO: renamed from: g */
        public String f27475g;

        /* JADX INFO: renamed from: h */
        public PendingIntent f27476h;

        /* JADX INFO: renamed from: i */
        public PendingIntent f27477i;

        /* JADX INFO: renamed from: j */
        public RemoteViews f27478j;

        /* JADX INFO: renamed from: k */
        public IconCompat f27479k;

        /* JADX INFO: renamed from: l */
        public CharSequence f27480l;

        /* JADX INFO: renamed from: m */
        public int f27481m;

        /* JADX INFO: renamed from: n */
        public int f27482n;

        /* JADX INFO: renamed from: o */
        public boolean f27483o;

        /* JADX INFO: renamed from: p */
        public boolean f27484p;

        /* JADX INFO: renamed from: q */
        public i f27485q;

        /* JADX INFO: renamed from: r */
        public CharSequence f27486r;

        /* JADX INFO: renamed from: s */
        public CharSequence f27487s;

        /* JADX INFO: renamed from: t */
        public CharSequence[] f27488t;

        /* JADX INFO: renamed from: u */
        public int f27489u;

        /* JADX INFO: renamed from: v */
        public int f27490v;

        /* JADX INFO: renamed from: w */
        public boolean f27491w;

        /* JADX INFO: renamed from: x */
        public String f27492x;

        /* JADX INFO: renamed from: y */
        public boolean f27493y;

        /* JADX INFO: renamed from: z */
        public String f27494z;

        /* JADX INFO: renamed from: k2.k$f$a */
        public static class a {
            /* JADX INFO: renamed from: a */
            public static AudioAttributes m29222a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            /* JADX INFO: renamed from: b */
            public static AudioAttributes.Builder m29223b() {
                return new AudioAttributes.Builder();
            }

            /* JADX INFO: renamed from: c */
            public static AudioAttributes.Builder m29224c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            /* JADX INFO: renamed from: d */
            public static AudioAttributes.Builder m29225d(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public f(Context context, String str) {
            this.f27470b = new ArrayList<>();
            this.f27471c = new ArrayList<>();
            this.f27472d = new ArrayList<>();
            this.f27483o = true;
            this.f27446A = false;
            this.f27451F = 0;
            this.f27452G = 0;
            this.f27458M = 0;
            this.f27462Q = 0;
            this.f27463R = 0;
            Notification notification = new Notification();
            this.f27465T = notification;
            this.f27469a = context;
            this.f27457L = str;
            notification.when = System.currentTimeMillis();
            this.f27465T.audioStreamType = -1;
            this.f27482n = 0;
            this.f27468W = new ArrayList<>();
            this.f27464S = true;
        }

        /* JADX INFO: renamed from: f */
        public static CharSequence m29186f(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* JADX INFO: renamed from: A */
        public f m29187A(int i10) {
            this.f27482n = i10;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public f m29188B(boolean z10) {
            this.f27483o = z10;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public f m29189C(int i10) {
            this.f27465T.icon = i10;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public f m29190D(Uri uri) {
            Notification notification = this.f27465T;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderM29225d = a.m29225d(a.m29224c(a.m29223b(), 4), 5);
            this.f27465T.audioAttributes = a.m29222a(builderM29225d);
            return this;
        }

        /* JADX INFO: renamed from: E */
        public f m29191E(i iVar) {
            if (this.f27485q != iVar) {
                this.f27485q = iVar;
                if (iVar != null) {
                    iVar.m29254g(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: F */
        public f m29192F(CharSequence charSequence) {
            this.f27465T.tickerText = m29186f(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: G */
        public f m29193G(long j10) {
            this.f27461P = j10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public f m29194H(long[] jArr) {
            this.f27465T.vibrate = jArr;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public f m29195I(int i10) {
            this.f27452G = i10;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public f m29196J(long j10) {
            this.f27465T.when = j10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public f m29197a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f27470b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public f m29198b(a aVar) {
            if (aVar != null) {
                this.f27470b.add(aVar);
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public f m29199c(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.f27450E;
                if (bundle2 == null) {
                    this.f27450E = new Bundle(bundle);
                    return this;
                }
                bundle2.putAll(bundle);
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Notification m29200d() {
            return new C6957l(this).m29258c();
        }

        /* JADX INFO: renamed from: e */
        public Bundle m29201e() {
            if (this.f27450E == null) {
                this.f27450E = new Bundle();
            }
            return this.f27450E;
        }

        /* JADX INFO: renamed from: g */
        public f m29202g(boolean z10) {
            m29212q(16, z10);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public f m29203h(String str) {
            this.f27449D = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public f m29204i(String str) {
            this.f27457L = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public f m29205j(int i10) {
            this.f27451F = i10;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public f m29206k(RemoteViews remoteViews) {
            this.f27465T.contentView = remoteViews;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public f m29207l(PendingIntent pendingIntent) {
            this.f27476h = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public f m29208m(CharSequence charSequence) {
            this.f27474f = m29186f(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public f m29209n(CharSequence charSequence) {
            this.f27473e = m29186f(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public f m29210o(int i10) {
            Notification notification = this.f27465T;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* JADX INFO: renamed from: p */
        public f m29211p(PendingIntent pendingIntent) {
            this.f27465T.deleteIntent = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public final void m29212q(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.f27465T;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.f27465T;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        /* JADX INFO: renamed from: r */
        public f m29213r(PendingIntent pendingIntent, boolean z10) {
            this.f27477i = pendingIntent;
            m29212q(Barcode.FORMAT_ITF, z10);
            return this;
        }

        /* JADX INFO: renamed from: s */
        public f m29214s(String str) {
            this.f27492x = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public f m29215t(boolean z10) {
            this.f27493y = z10;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public f m29216u(Bitmap bitmap) {
            this.f27479k = bitmap == null ? null : IconCompat.m1931c(C6956k.m29157d(this.f27469a, bitmap));
            return this;
        }

        /* JADX INFO: renamed from: v */
        public f m29217v(int i10, int i11, int i12) {
            Notification notification = this.f27465T;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        /* JADX INFO: renamed from: w */
        public f m29218w(boolean z10) {
            this.f27446A = z10;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public f m29219x(int i10) {
            this.f27481m = i10;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public f m29220y(boolean z10) {
            m29212q(2, z10);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public f m29221z(boolean z10) {
            m29212q(8, z10);
            return this;
        }

        @Deprecated
        public f(Context context) {
            this(context, null);
        }
    }
}
