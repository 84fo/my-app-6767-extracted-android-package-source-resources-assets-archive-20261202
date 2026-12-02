package p235k2;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p261l2.C7420d;
import p519w1.C12397b;

/* JADX INFO: renamed from: k2.l */
/* JADX INFO: loaded from: classes.dex */
public class C6957l implements InterfaceC6955j {

    /* JADX INFO: renamed from: a */
    public final Context f27510a;

    /* JADX INFO: renamed from: b */
    public final Notification.Builder f27511b;

    /* JADX INFO: renamed from: c */
    public final C6956k.f f27512c;

    /* JADX INFO: renamed from: d */
    public RemoteViews f27513d;

    /* JADX INFO: renamed from: e */
    public RemoteViews f27514e;

    /* JADX INFO: renamed from: f */
    public final List<Bundle> f27515f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final Bundle f27516g = new Bundle();

    /* JADX INFO: renamed from: h */
    public int f27517h;

    /* JADX INFO: renamed from: i */
    public RemoteViews f27518i;

    /* JADX INFO: renamed from: k2.l$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m29261a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Action.Builder m29262b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Action.Builder m29263c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Action m29264d(Notification.Action.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m29265e(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        /* JADX INFO: renamed from: f */
        public static Notification.Builder m29266f(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        /* JADX INFO: renamed from: g */
        public static Notification.Builder m29267g(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        /* JADX INFO: renamed from: h */
        public static Notification.Builder m29268h(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: renamed from: k2.l$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m29269a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m29270b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m29271c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m29272d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m29273e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        /* JADX INFO: renamed from: f */
        public static Notification.Builder m29274f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: k2.l$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static Notification.Action.Builder m29275a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m29276b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m29277c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: renamed from: k2.l$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static Notification.Action.Builder m29278a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m29279b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m29280c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m29281d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m29282e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: renamed from: k2.l$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m29283a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m29284b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Builder m29285c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m29286d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        /* JADX INFO: renamed from: e */
        public static Notification.Builder m29287e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        /* JADX INFO: renamed from: f */
        public static Notification.Builder m29288f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* JADX INFO: renamed from: g */
        public static Notification.Builder m29289g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: renamed from: k2.l$f */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m29290a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Action.Builder m29291b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: renamed from: k2.l$g */
    public static class g {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m29292a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m29293b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* JADX INFO: renamed from: c */
        public static Notification.Action.Builder m29294c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        /* JADX INFO: renamed from: d */
        public static Notification.Builder m29295d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: renamed from: k2.l$h */
    public static class h {
        /* JADX INFO: renamed from: a */
        public static Notification.Action.Builder m29296a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        /* JADX INFO: renamed from: b */
        public static Notification.Builder m29297b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: k2.l$i */
    public static final class i {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m29298a(Notification.Builder builder, String str) {
            return builder.setShortCriticalText(str);
        }
    }

    public C6957l(C6956k.f fVar) {
        int i10;
        this.f27512c = fVar;
        Context context = fVar.f27469a;
        this.f27510a = context;
        Notification.Builder builderM29283a = e.m29283a(context, fVar.f27457L);
        this.f27511b = builderM29283a;
        Notification notification = fVar.f27465T;
        int i11 = 0;
        builderM29283a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, fVar.f27478j).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(fVar.f27473e).setContentText(fVar.f27474f).setContentInfo(fVar.f27480l).setContentIntent(fVar.f27476h).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(fVar.f27477i, (notification.flags & Barcode.FORMAT_ITF) != 0).setNumber(fVar.f27481m).setProgress(fVar.f27489u, fVar.f27490v, fVar.f27491w);
        IconCompat iconCompat = fVar.f27479k;
        c.m29276b(builderM29283a, iconCompat == null ? null : iconCompat.m1945p(context));
        builderM29283a.setSubText(fVar.f27486r).setUsesChronometer(fVar.f27484p).setPriority(fVar.f27482n);
        C6956k.i iVar = fVar.f27485q;
        if (iVar instanceof C6956k.g) {
            ArrayList<C6956k.a> arrayListM29227i = ((C6956k.g) iVar).m29227i();
            int size = arrayListM29227i.size();
            int i12 = 0;
            while (i12 < size) {
                C6956k.a aVar = arrayListM29227i.get(i12);
                i12++;
                m29257b(aVar);
            }
        } else {
            ArrayList<C6956k.a> arrayList = fVar.f27470b;
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                C6956k.a aVar2 = arrayList.get(i13);
                i13++;
                m29257b(aVar2);
            }
        }
        Bundle bundle = fVar.f27450E;
        if (bundle != null) {
            this.f27516g.putAll(bundle);
        }
        int i14 = Build.VERSION.SDK_INT;
        this.f27513d = fVar.f27454I;
        this.f27514e = fVar.f27455J;
        this.f27511b.setShowWhen(fVar.f27483o);
        a.m29267g(this.f27511b, fVar.f27446A);
        a.m29265e(this.f27511b, fVar.f27492x);
        a.m29268h(this.f27511b, fVar.f27494z);
        a.m29266f(this.f27511b, fVar.f27493y);
        this.f27517h = fVar.f27462Q;
        b.m29270b(this.f27511b, fVar.f27449D);
        b.m29271c(this.f27511b, fVar.f27451F);
        b.m29274f(this.f27511b, fVar.f27452G);
        b.m29272d(this.f27511b, fVar.f27453H);
        b.m29273e(this.f27511b, notification.sound, notification.audioAttributes);
        List listM29255e = i14 < 28 ? m29255e(m29256g(fVar.f27471c), fVar.f27468W) : fVar.f27468W;
        if (listM29255e != null && !listM29255e.isEmpty()) {
            Iterator it = listM29255e.iterator();
            while (it.hasNext()) {
                b.m29269a(this.f27511b, (String) it.next());
            }
        }
        this.f27518i = fVar.f27456K;
        if (fVar.f27472d.size() > 0) {
            Bundle bundle2 = fVar.m29201e().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i15 = 0; i15 < fVar.f27472d.size(); i15++) {
                bundle4.putBundle(Integer.toString(i15), C6958m.m29299a(fVar.f27472d.get(i15)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            fVar.m29201e().putBundle("android.car.EXTENSIONS", bundle2);
            this.f27516g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i16 = Build.VERSION.SDK_INT;
        Object obj = fVar.f27467V;
        if (obj != null) {
            c.m29277c(this.f27511b, obj);
        }
        this.f27511b.setExtras(fVar.f27450E);
        d.m29282e(this.f27511b, fVar.f27488t);
        RemoteViews remoteViews = fVar.f27454I;
        if (remoteViews != null) {
            d.m29280c(this.f27511b, remoteViews);
        }
        RemoteViews remoteViews2 = fVar.f27455J;
        if (remoteViews2 != null) {
            d.m29279b(this.f27511b, remoteViews2);
        }
        RemoteViews remoteViews3 = fVar.f27456K;
        if (remoteViews3 != null) {
            d.m29281d(this.f27511b, remoteViews3);
        }
        e.m29284b(this.f27511b, fVar.f27458M);
        e.m29287e(this.f27511b, fVar.f27487s);
        e.m29288f(this.f27511b, fVar.f27459N);
        e.m29289g(this.f27511b, fVar.f27461P);
        e.m29286d(this.f27511b, fVar.f27462Q);
        if (fVar.f27448C) {
            e.m29285c(this.f27511b, fVar.f27447B);
        }
        if (!TextUtils.isEmpty(fVar.f27457L)) {
            this.f27511b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i16 >= 28) {
            ArrayList<C6963r> arrayList2 = fVar.f27471c;
            int size3 = arrayList2.size();
            while (i11 < size3) {
                C6963r c6963r = arrayList2.get(i11);
                i11++;
                f.m29290a(this.f27511b, c6963r.m29348i());
            }
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 29) {
            g.m29292a(this.f27511b, fVar.f27464S);
            g.m29293b(this.f27511b, C6956k.e.m29185a(null));
            C7420d c7420d = fVar.f27460O;
            if (c7420d != null) {
                g.m29295d(this.f27511b, c7420d.m31013c());
            }
        }
        if (i17 >= 31 && (i10 = fVar.f27463R) != 0) {
            h.m29297b(this.f27511b, i10);
        }
        if (i17 >= 36) {
            i.m29298a(this.f27511b, fVar.f27475g);
        }
        if (fVar.f27466U) {
            if (this.f27512c.f27493y) {
                this.f27517h = 2;
            } else {
                this.f27517h = 1;
            }
            this.f27511b.setVibrate(null);
            this.f27511b.setSound(null);
            int i18 = notification.defaults & (-4);
            notification.defaults = i18;
            this.f27511b.setDefaults(i18);
            if (TextUtils.isEmpty(this.f27512c.f27492x)) {
                a.m29265e(this.f27511b, "silent");
            }
            e.m29286d(this.f27511b, this.f27517h);
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<String> m29255e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C12397b c12397b = new C12397b(list.size() + list2.size());
        c12397b.addAll(list);
        c12397b.addAll(list2);
        return new ArrayList(c12397b);
    }

    /* JADX INFO: renamed from: g */
    public static List<String> m29256g(List<C6963r> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C6963r> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m29347h());
        }
        return arrayList;
    }

    @Override // p235k2.InterfaceC6955j
    /* JADX INFO: renamed from: a */
    public Notification.Builder mo29153a() {
        return this.f27511b;
    }

    /* JADX INFO: renamed from: b */
    public final void m29257b(C6956k.a aVar) {
        IconCompat iconCompatM29161d = aVar.m29161d();
        Notification.Action.Builder builderM29275a = c.m29275a(iconCompatM29161d != null ? iconCompatM29161d.m1944o() : null, aVar.m29165h(), aVar.m29158a());
        if (aVar.m29162e() != null) {
            for (RemoteInput remoteInput : C6965t.m29363b(aVar.m29162e())) {
                a.m29263c(builderM29275a, remoteInput);
            }
        }
        Bundle bundle = aVar.m29160c() != null ? new Bundle(aVar.m29160c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m29159b());
        int i10 = Build.VERSION.SDK_INT;
        d.m29278a(builderM29275a, aVar.m29159b());
        bundle.putInt("android.support.action.semanticAction", aVar.m29163f());
        if (i10 >= 28) {
            f.m29291b(builderM29275a, aVar.m29163f());
        }
        if (i10 >= 29) {
            g.m29294c(builderM29275a, aVar.m29167j());
        }
        if (i10 >= 31) {
            h.m29296a(builderM29275a, aVar.m29166i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.m29164g());
        a.m29262b(builderM29275a, bundle);
        a.m29261a(this.f27511b, a.m29264d(builderM29275a));
    }

    /* JADX INFO: renamed from: c */
    public Notification m29258c() {
        Bundle bundleM29154a;
        RemoteViews remoteViewsM29253f;
        RemoteViews remoteViewsM29251d;
        C6956k.i iVar = this.f27512c.f27485q;
        if (iVar != null) {
            iVar.mo29175b(this);
        }
        RemoteViews remoteViewsM29252e = iVar != null ? iVar.m29252e(this) : null;
        Notification notificationM29259d = m29259d();
        if (remoteViewsM29252e != null) {
            notificationM29259d.contentView = remoteViewsM29252e;
        } else {
            RemoteViews remoteViews = this.f27512c.f27454I;
            if (remoteViews != null) {
                notificationM29259d.contentView = remoteViews;
            }
        }
        if (iVar != null && (remoteViewsM29251d = iVar.m29251d(this)) != null) {
            notificationM29259d.bigContentView = remoteViewsM29251d;
        }
        if (iVar != null && (remoteViewsM29253f = this.f27512c.f27485q.m29253f(this)) != null) {
            notificationM29259d.headsUpContentView = remoteViewsM29253f;
        }
        if (iVar != null && (bundleM29154a = C6956k.m29154a(notificationM29259d)) != null) {
            iVar.mo29183a(bundleM29154a);
        }
        return notificationM29259d;
    }

    /* JADX INFO: renamed from: d */
    public Notification m29259d() {
        return this.f27511b.build();
    }

    /* JADX INFO: renamed from: f */
    public Context m29260f() {
        return this.f27510a;
    }
}
