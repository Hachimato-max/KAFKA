import java.util.ArrayList;

public class Consumer {
    private Partition partition = new Partition();
    private long currentOffset = 0;

    public Consumer(Partition partition){
        this.partition = partition;
        this.currentOffset = 0;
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

    public static void main(String[] args){
        Partition partition = new Partition();
        partition.append("A");
        partition.append("B");
        partition.append("C");
        partition.append("D");
        partition.append("E");
        partition.append("F");
        partition.append("G");
        partition.append("H");
        Consumer consumerA = new Consumer(partition);
        Consumer consumerB = new Consumer(partition);
        System.out.println(consumerA.poll(3));
        System.out.println(consumerA.getCurrentOffset());
        System.out.println(consumerA.poll(3));
        System.out.println(consumerA.getCurrentOffset());
        System.out.println(consumerB.poll(2));
        System.out.println(consumerB.getCurrentOffset());
        System.out.println(consumerA.poll(3));
        System.out.println(consumerA.getCurrentOffset());
        System.out.println(consumerA.poll(3));
        System.out.println(consumerA.getCurrentOffset());
        consumerB.seek(5);
        System.out.println(consumerB.getCurrentOffset());
        System.out.println(consumerB.poll(2));
        System.out.println(consumerB.getCurrentOffset());
        consumerA.seek(0);
        System.out.println(consumerA.getCurrentOffset());
        System.out.println(consumerA.poll(2));
        System.out.println(consumerA.getCurrentOffset());
    }
}
