// Shows strong, soft, weak and phantom references and what get() returns for each
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

public class ReferenceTypes {
    public static void main(String[] args) {
        // Separate objects: if one object had both a soft and a weak reference,
        // it would count as softly reachable and the weak reference would not be cleared
        byte[] softData = new byte[1024];
        byte[] weakData = new byte[1024];
        byte[] phantomData = new byte[1024];

        SoftReference<byte[]> soft = new SoftReference<>(softData);
        WeakReference<byte[]> weak = new WeakReference<>(weakData);
        PhantomReference<byte[]> phantom = new PhantomReference<>(phantomData, new ReferenceQueue<>());

        // While a strong reference exists, soft and weak references are guaranteed to work
        System.out.println(soft.get() != null); // true
        System.out.println(weak.get() != null); // true
        System.out.println(phantom.get());      // null (always, by design)

        // Drop the strong references
        softData = null;
        weakData = null;
        phantomData = null;
        System.gc(); // only a request

        // NOT guaranteed: the results below can differ between JVMs and runs.
        // Typically the weak one is cleared and the soft one is kept while memory is plentiful.
        System.out.println("weak after gc: " + (weak.get() == null ? "cleared" : "still there")); // typical: cleared
        System.out.println("soft after gc: " + (soft.get() == null ? "cleared" : "still there")); // typical: still there
    }
}
