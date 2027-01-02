import java.io.IOException;
import java.util.ArrayList;
import java.io.IOException;

public class Consumer {
    private Partition partition;
    private long currentOffset;
    private OffsetStore offsetStore;

    public Consumer(Partition partition, OffsetStore offsetStore) throws IOException {
        this.partition = partition;
        this.offsetStore = offsetStore;
        long savedOffset = offsetStore.load();
        if(savedOffset < 0 || savedOffset > partition.getLogEndOffset()){
            throw new IOException("Invalid saved offset");
        }
        this.currentOffset = savedOffset;
    }

    public long getCurrentOffset(){
        return this.currentOffset;
    }

    public ArrayList<String> poll(int maxCount){
        ArrayList<String> result = partition.readBatch(currentOffset, maxCount);
        currentOffset += result.size();
        return result;
    }

    public void seek(long offset){
        if(offset < 0 || offset > partition.getLogEndOffset()){
            return;
        }
        currentOffset = offset;
    }

    public void commit() throws IOException{
        offsetStore.save(currentOffset);
    }

    public static void main(String[] args) throws IOException{

        Partition partition = new Partition();
        OffsetStore offsetStore = new OffsetStore("consumer.offset");
        partition.append("A");
        partition.append("B");
        partition.append("C");
        partition.append("D");
        partition.append("E");
        partition.append("F");
        partition.append("G");
        partition.append("H");
        Consumer consumer = new Consumer(partition, offsetStore);
        System.out.println(consumer.getCurrentOffset());
        System.out.println(consumer.poll(3));
        System.out.println(consumer.getCurrentOffset());
        consumer.commit();

    }
}
