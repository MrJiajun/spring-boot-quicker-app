package kingdee.fm.designMode.aggregate.iterator;

public class TopicIterator implements MyIterator<Topic>{

    private Topic[] topics;

    private int position;

    public TopicIterator(Topic[] topics){
        this.position = 0;
        this.topics = topics;
    }

    @Override
    public void reset() {
        position = 0;
    }

    @Override
    public Topic next() {
        return topics[position++];
    }

    @Override
    public Topic getCurrentElement() {
        return topics[position];
    }

    @Override
    public boolean hasNext() {
        if(position >= topics.length)
            return false;
        else
            return true;
    }
}
