package consumers;

public class MeterLookup {

    public static Consumer search(Consumer consumers[], int count, int meterId)
    {
        int low = 0;
        int high = count - 1;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(consumers[mid].meterId == meterId)
                return consumers[mid];

            else if(consumers[mid].meterId < meterId)
                low = mid + 1;

            else
                high = mid - 1;
        }

        return null;
    }
}