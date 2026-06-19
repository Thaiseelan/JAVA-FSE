class Product{
    int id;
    String name;
    double price;

    Product(int id,String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }

    void display(){
        System.out.println("ID: "+id+", Product: "+name+", Price: "+price);
    }
}

class ProductSearch{

    public Product binarySearch(Product products[],int id){

        int low=0;
        int high=products.length-1;

        while(low<=high){

            int mid=(low+high)/2;

            if(products[mid].id==id){
                return products[mid];
            }

            else if(products[mid].id<id){
                low=mid+1;
            }

            else{
                high=mid-1;
            }
        }

        return null;
    }
}

class EcomSearch{

    public static void main(String[] args){

        Product products[]={
                new Product(101,"Cricket bat",5000),
                new Product(102,"Kookaburra ball",15000),
                new Product(103,"Keeping Gloves",3000),
                new Product(104,"Helmet",1500)
        };

        ProductSearch search=new ProductSearch();

        Product result=search.binarySearch(products,101);

        if(result!=null){
            System.out.println("Product Found:");
            result.display();
        }
        else{
            System.out.println("Product not found");
        }
    }
}