package p371q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: renamed from: q.c */
/* JADX INFO: loaded from: classes.dex */
public class C10155c extends DataSetObservable {

    /* JADX INFO: renamed from: m */
    public static final String f38167m = "c";

    /* JADX INFO: renamed from: n */
    public static final Object f38168n = new Object();

    /* JADX INFO: renamed from: o */
    public static final Map<String, C10155c> f38169o = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Context f38173d;

    /* JADX INFO: renamed from: e */
    public final String f38174e;

    /* JADX INFO: renamed from: f */
    public Intent f38175f;

    /* JADX INFO: renamed from: a */
    public final Object f38170a = new Object();

    /* JADX INFO: renamed from: b */
    public final List<a> f38171b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List<d> f38172c = new ArrayList();

    /* JADX INFO: renamed from: g */
    public b f38176g = new c();

    /* JADX INFO: renamed from: h */
    public int f38177h = 50;

    /* JADX INFO: renamed from: i */
    public boolean f38178i = true;

    /* JADX INFO: renamed from: j */
    public boolean f38179j = false;

    /* JADX INFO: renamed from: k */
    public boolean f38180k = true;

    /* JADX INFO: renamed from: l */
    public boolean f38181l = false;

    /* JADX INFO: renamed from: q.c$a */
    public static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: a */
        public final ResolveInfo f38182a;

        /* JADX INFO: renamed from: b */
        public float f38183b;

        public a(ResolveInfo resolveInfo) {
            this.f38182a = resolveInfo;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Float.floatToIntBits(aVar.f38183b) - Float.floatToIntBits(this.f38183b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && Float.floatToIntBits(this.f38183b) == Float.floatToIntBits(((a) obj).f38183b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f38183b) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.f38182a.toString() + "; weight:" + new BigDecimal(this.f38183b) + "]";
        }
    }

    /* JADX INFO: renamed from: q.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo40584a(Intent intent, List<a> list, List<d> list2);
    }

    /* JADX INFO: renamed from: q.c$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final Map<ComponentName, a> f38184a = new HashMap();

        @Override // p371q.C10155c.b
        /* JADX INFO: renamed from: a */
        public void mo40584a(Intent intent, List<a> list, List<d> list2) {
            Map<ComponentName, a> map = this.f38184a;
            map.clear();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar = list.get(i10);
                aVar.f38183b = 0.0f;
                ActivityInfo activityInfo = aVar.f38182a.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), aVar);
            }
            float f10 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                d dVar = list2.get(size2);
                a aVar2 = map.get(dVar.f38185a);
                if (aVar2 != null) {
                    aVar2.f38183b += dVar.f38187c * f10;
                    f10 *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    /* JADX INFO: renamed from: q.c$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final ComponentName f38185a;

        /* JADX INFO: renamed from: b */
        public final long f38186b;

        /* JADX INFO: renamed from: c */
        public final float f38187c;

        public d(String str, long j10, float f10) {
            this(ComponentName.unflattenFromString(str), j10, f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            ComponentName componentName = this.f38185a;
            if (componentName == null) {
                if (dVar.f38185a != null) {
                    return false;
                }
            } else if (!componentName.equals(dVar.f38185a)) {
                return false;
            }
            return this.f38186b == dVar.f38186b && Float.floatToIntBits(this.f38187c) == Float.floatToIntBits(dVar.f38187c);
        }

        public int hashCode() {
            ComponentName componentName = this.f38185a;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j10 = this.f38186b;
            return ((((iHashCode + 31) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Float.floatToIntBits(this.f38187c);
        }

        public String toString() {
            return "[; activity:" + this.f38185a + "; time:" + this.f38186b + "; weight:" + new BigDecimal(this.f38187c) + "]";
        }

        public d(ComponentName componentName, long j10, float f10) {
            this.f38185a = componentName;
            this.f38186b = j10;
            this.f38187c = f10;
        }
    }

    /* JADX INFO: renamed from: q.c$e */
    public final class e extends AsyncTask<Object, Void, Void> {
        public e() {
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0076 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = C10155c.this.f38173d.openFileOutput(str, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "historical-records");
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        d dVar = (d) list.remove(0);
                        xmlSerializerNewSerializer.startTag(null, "historical-record");
                        xmlSerializerNewSerializer.attribute(null, "activity", dVar.f38185a.flattenToString());
                        xmlSerializerNewSerializer.attribute(null, "time", String.valueOf(dVar.f38186b));
                        xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(dVar.f38187c));
                        xmlSerializerNewSerializer.endTag(null, "historical-record");
                    }
                    xmlSerializerNewSerializer.endTag(null, "historical-records");
                    xmlSerializerNewSerializer.endDocument();
                } catch (IOException e10) {
                    Log.e(C10155c.f38167m, "Error writing historical record file: " + C10155c.this.f38174e, e10);
                } catch (IllegalStateException e11) {
                    Log.e(C10155c.f38167m, "Error writing historical record file: " + C10155c.this.f38174e, e11);
                } catch (IllegalArgumentException e12) {
                    Log.e(C10155c.f38167m, "Error writing historical record file: " + C10155c.this.f38174e, e12);
                } finally {
                    C10155c.this.f38178i = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                return null;
            } catch (FileNotFoundException e13) {
                Log.e(C10155c.f38167m, "Error writing historical record file: " + str, e13);
                return null;
            }
        }
    }

    public C10155c(Context context, String str) {
        this.f38173d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f38174e = str;
            return;
        }
        this.f38174e = str + ".xml";
    }

    /* JADX INFO: renamed from: d */
    public static C10155c m40567d(Context context, String str) {
        C10155c c10155c;
        synchronized (f38168n) {
            try {
                Map<String, C10155c> map = f38169o;
                c10155c = map.get(str);
                if (c10155c == null) {
                    c10155c = new C10155c(context, str);
                    map.put(str, c10155c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c10155c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m40568a(d dVar) {
        boolean zAdd = this.f38172c.add(dVar);
        if (zAdd) {
            this.f38180k = true;
            m40578l();
            m40577k();
            m40582p();
            notifyChanged();
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public Intent m40569b(int i10) {
        synchronized (this.f38170a) {
            try {
                if (this.f38175f == null) {
                    return null;
                }
                m40570c();
                ActivityInfo activityInfo = this.f38171b.get(i10).f38182a.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f38175f);
                intent.setComponent(componentName);
                m40568a(new d(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m40570c() {
        boolean zM40576j = m40576j() | m40579m();
        m40578l();
        if (zM40576j) {
            m40582p();
            notifyChanged();
        }
    }

    /* JADX INFO: renamed from: e */
    public ResolveInfo m40571e(int i10) {
        ResolveInfo resolveInfo;
        synchronized (this.f38170a) {
            m40570c();
            resolveInfo = this.f38171b.get(i10).f38182a;
        }
        return resolveInfo;
    }

    /* JADX INFO: renamed from: f */
    public int m40572f() {
        int size;
        synchronized (this.f38170a) {
            m40570c();
            size = this.f38171b.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: g */
    public int m40573g(ResolveInfo resolveInfo) {
        synchronized (this.f38170a) {
            try {
                m40570c();
                List<a> list = this.f38171b;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (list.get(i10).f38182a == resolveInfo) {
                        return i10;
                    }
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public ResolveInfo m40574h() {
        synchronized (this.f38170a) {
            try {
                m40570c();
                if (this.f38171b.isEmpty()) {
                    return null;
                }
                return this.f38171b.get(0).f38182a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public int m40575i() {
        int size;
        synchronized (this.f38170a) {
            m40570c();
            size = this.f38172c.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m40576j() {
        if (!this.f38181l || this.f38175f == null) {
            return false;
        }
        this.f38181l = false;
        this.f38171b.clear();
        List<ResolveInfo> listQueryIntentActivities = this.f38173d.getPackageManager().queryIntentActivities(this.f38175f, 0);
        int size = listQueryIntentActivities.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f38171b.add(new a(listQueryIntentActivities.get(i10)));
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final void m40577k() {
        if (!this.f38179j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f38180k) {
            this.f38180k = false;
            if (TextUtils.isEmpty(this.f38174e)) {
                return;
            }
            new e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f38172c), this.f38174e);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m40578l() {
        int size = this.f38172c.size() - this.f38177h;
        if (size <= 0) {
            return;
        }
        this.f38180k = true;
        for (int i10 = 0; i10 < size; i10++) {
            this.f38172c.remove(0);
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m40579m() throws IOException {
        if (!this.f38178i || !this.f38180k || TextUtils.isEmpty(this.f38174e)) {
            return false;
        }
        this.f38178i = false;
        this.f38179j = true;
        m40580n();
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m40580n() throws IOException {
        try {
            FileInputStream fileInputStreamOpenFileInput = this.f38173d.openFileInput(this.f38174e);
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                    }
                    if (!"historical-records".equals(xmlPullParserNewPullParser.getName())) {
                        throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                    }
                    List<d> list = this.f38172c;
                    list.clear();
                    while (true) {
                        int next2 = xmlPullParserNewPullParser.next();
                        if (next2 == 1) {
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                                return;
                            }
                            return;
                        } else if (next2 != 3 && next2 != 4) {
                            if (!"historical-record".equals(xmlPullParserNewPullParser.getName())) {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                            list.add(new d(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                        }
                    }
                } catch (IOException e10) {
                    Log.e(f38167m, "Error reading historical recrod file: " + this.f38174e, e10);
                    if (fileInputStreamOpenFileInput == null) {
                        return;
                    }
                    fileInputStreamOpenFileInput.close();
                } catch (XmlPullParserException e11) {
                    Log.e(f38167m, "Error reading historical recrod file: " + this.f38174e, e11);
                    if (fileInputStreamOpenFileInput == null) {
                        return;
                    }
                    fileInputStreamOpenFileInput.close();
                }
            } catch (Throwable th2) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException | IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: o */
    public void m40581o(int i10) {
        synchronized (this.f38170a) {
            try {
                m40570c();
                a aVar = this.f38171b.get(i10);
                a aVar2 = this.f38171b.get(0);
                float f10 = aVar2 != null ? (aVar2.f38183b - aVar.f38183b) + 5.0f : 1.0f;
                ActivityInfo activityInfo = aVar.f38182a.activityInfo;
                m40568a(new d(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f10));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m40582p() {
        if (this.f38176g == null || this.f38175f == null || this.f38171b.isEmpty() || this.f38172c.isEmpty()) {
            return false;
        }
        this.f38176g.mo40584a(this.f38175f, this.f38171b, Collections.unmodifiableList(this.f38172c));
        return true;
    }
}
