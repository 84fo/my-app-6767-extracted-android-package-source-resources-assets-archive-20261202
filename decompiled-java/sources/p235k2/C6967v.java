package p235k2;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p261l2.C7418b;

/* JADX INFO: renamed from: k2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6967v implements Iterable<Intent> {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Intent> f27572a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final Context f27573b;

    /* JADX INFO: renamed from: k2.v$a */
    public interface a {
        /* JADX INFO: renamed from: t */
        Intent mo28305t();
    }

    public C6967v(Context context) {
        this.f27573b = context;
    }

    /* JADX INFO: renamed from: d */
    public static C6967v m29382d(Context context) {
        return new C6967v(context);
    }

    /* JADX INFO: renamed from: a */
    public C6967v m29383a(Intent intent) {
        this.f27572a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public C6967v m29384b(Activity activity) {
        Intent intentMo28305t = activity instanceof a ? ((a) activity).mo28305t() : null;
        if (intentMo28305t == null) {
            intentMo28305t = C6954i.m29147a(activity);
        }
        if (intentMo28305t != null) {
            ComponentName component = intentMo28305t.getComponent();
            if (component == null) {
                component = intentMo28305t.resolveActivity(this.f27573b.getPackageManager());
            }
            m29385c(component);
            m29383a(intentMo28305t);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6967v m29385c(ComponentName componentName) {
        int size = this.f27572a.size();
        try {
            Intent intentM29148b = C6954i.m29148b(this.f27573b, componentName);
            while (intentM29148b != null) {
                this.f27572a.add(size, intentM29148b);
                intentM29148b = C6954i.m29148b(this.f27573b, intentM29148b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m29386e() {
        m29387f(null);
    }

    /* JADX INFO: renamed from: f */
    public void m29387f(Bundle bundle) {
        if (this.f27572a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f27572a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (C7418b.m30995o(this.f27573b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f27573b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f27572a.iterator();
    }
}
